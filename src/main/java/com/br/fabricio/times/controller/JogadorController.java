package com.br.fabricio.times.controller;

import com.br.fabricio.times.dto.JogadorDTO;
import com.br.fabricio.times.model.JogadorModel;
import com.br.fabricio.times.model.TimeModel;
import com.br.fabricio.times.service.JogadorService;
import com.br.fabricio.times.service.TimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/jogadores")
public class JogadorController {

    @Autowired
    private JogadorService jogadorService;

    @Autowired
    private TimeService timeService;

    @GetMapping
    public ModelAndView index(
            @PageableDefault(size = 5, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(defaultValue = "") String search) {

        Page<JogadorModel> page = jogadorService.findPaginatedAndSearch(search, pageable);

        ModelAndView mv = new ModelAndView("jogadores/index");
        mv.addObject("page", page);
        mv.addObject("search", search);
        mv.addObject("posicoes", getPosicoesList());
        return mv;
    }

    private List<String> getPosicoesList() {
        return List.of("Goleiro", "Zagueiro", "Lateral-Direito", "Meia", "Atacante");
    }

    @GetMapping("/create")
    public ModelAndView create() {
        ModelAndView mv = new ModelAndView("jogadores/create");
        mv.addObject("jogadorDTO", new JogadorDTO());
        // Envia a lista de Times para popular o campo SELECT (1:N)
        mv.addObject("times", timeService.findAll());
        return mv;
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("jogadorDTO") JogadorDTO jogadorDTO,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "redirect:/jogadores/create";
        }

        jogadorService.saveFromDTO(jogadorDTO);

        redirectAttributes.addFlashAttribute("message", "Jogador salvo com sucesso!");
        return "redirect:/jogadores";
    }



    @GetMapping("/{id}/edit")
    public ModelAndView edit(@PathVariable Long id) {
        // 1. Busca o JogadorModel no banco
        JogadorModel jogador = jogadorService.findById(id);

        // 2. Mapeamento Model para DTO para popular o formulário de edição
        JogadorDTO jogadorDTO = new JogadorDTO(
                jogador.getId(),
                jogador.getNome(),
                jogador.getPosicao(),
                jogador.getNumeroCamisa(),
                jogador.getTime().getId() // Pega apenas o ID do Time
        );

        ModelAndView mv = new ModelAndView("jogadores/edit");
        mv.addObject("jogadorDTO", jogadorDTO);

        // 3. Envia a lista completa de Times para o SELECT de mudança de Time (1:N)
        mv.addObject("times", timeService.findAll());
        return mv;
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("jogadorDTO") JogadorDTO jogadorDTO,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "redirect:/jogadores/" + id + "/edit";
        }
        JogadorModel existingJogador = jogadorService.findById(id);

        TimeModel novoTime = timeService.findById(jogadorDTO.getTimeId());

        existingJogador.setNome(jogadorDTO.getNome());
        existingJogador.setPosicao(jogadorDTO.getPosicao());
        existingJogador.setNumeroCamisa(jogadorDTO.getNumeroCamisa());
        existingJogador.setTime(novoTime);

        jogadorService.save(existingJogador);

        redirectAttributes.addFlashAttribute("message", "Jogador atualizado com sucesso!");
        return "redirect:/jogadores";
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        jogadorService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Jogador excluído com sucesso!");
        return "redirect:/jogadores";
    }


}