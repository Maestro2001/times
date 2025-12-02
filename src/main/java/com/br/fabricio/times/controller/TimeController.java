package com.br.fabricio.times.controller;

import com.br.fabricio.times.dto.TimeDTO;
import com.br.fabricio.times.model.TimeModel;
import com.br.fabricio.times.service.TimeService;
import org.springframework.stereotype.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/times")
public class TimeController {

    @Autowired
    private TimeService timeService;


    @GetMapping
    public String index(Model model) {
        List<TimeModel> times = timeService.findAll();

        model.addAttribute("times", times);

        return "times/index";
    }

    @GetMapping("/create")
    public ModelAndView create() {
        ModelAndView mv = new ModelAndView("times/create");

        mv.addObject("timeDTO", new TimeDTO());
        return mv;
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("timeDTO") TimeDTO timeDTO,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "times/create";
        }

        TimeModel time = new TimeModel();
        time.setNome(timeDTO.getNome());
        time.setCidade(timeDTO.getCidade());

        timeService.save(time);

        redirectAttributes.addFlashAttribute("message", "Time salvo com sucesso!");

        return "redirect:/times";
    }

    @GetMapping("/{id}/edit")
    public ModelAndView edit(@PathVariable Long id) {
        TimeModel time = timeService.findById(id);

        TimeDTO timeDTO = new TimeDTO(time.getId(), time.getNome(), time.getCidade());

        ModelAndView mv = new ModelAndView("times/edit");
        mv.addObject("timeDTO", timeDTO);
        return mv;
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("timeDTO") TimeDTO timeDTO,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "times/edit";
        }

        TimeModel existingTime = timeService.findById(id);
        existingTime.setNome(timeDTO.getNome());
        existingTime.setCidade(timeDTO.getCidade());

        timeService.save(existingTime);

        redirectAttributes.addFlashAttribute("message", "Time atualizado com sucesso!");
        return "redirect:/times";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        timeService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Time excluído com sucesso!");
        return "redirect:/times";
    }
}