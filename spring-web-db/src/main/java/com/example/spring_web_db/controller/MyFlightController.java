package com.example.spring_web_db.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.spring_web_db.bean.FlightBean;
import com.example.spring_web_db.dao.FlightDao;

@Controller
@RequestMapping("/myflight")
public class MyFlightController {
@Autowired
private FlightDao fdao;
@GetMapping("/")
public String home(Model model) {

    model.addAttribute("flights",
            fdao.findAll());

    return "index";
}

@GetMapping("/add")
public String addFlight(Model model) {

    model.addAttribute("flight",
            new FlightBean());

    return "add-flight";
}

@PostMapping("/save")
public String saveFlight(
        @ModelAttribute FlightBean flight) {

    fdao.save(flight);

    return "redirect:/myflight/";
}

@GetMapping("/edit/{id}")
public String editFlight(@PathVariable("id") int id, Model model) {
    java.util.Optional<FlightBean> flight = fdao.findById(id);
    if (flight.isPresent()) {
        model.addAttribute("flight", flight.get());
        return "add-flight";
    }
    return "redirect:/myflight/";
}

@GetMapping("/delete/{id}")
public String deleteFlight(@PathVariable("id") int id) {
    fdao.deleteById(id);
    return "redirect:/myflight/";
}
}