package com.dgp.turismomvc.web.publics;

import com.dgp.turismomvc.service.DistritoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Público: listado y detalle de distritos.
 */
@Controller
public class DistritoPublicController {

    private final DistritoService service;

    public DistritoPublicController(DistritoService service) {
        this.service = service;
    }

    @GetMapping("/distritos")
    public String list(@RequestParam(name = "num", required = false) Integer num, Model model) {
        if (num != null) {
            return "redirect:/distritos/" + num;
        }
        model.addAttribute("distritos", service.listAll());
        return "distritos/list";
    }

    @GetMapping("/distritos/{distritoN}")
    public String detail(@PathVariable int distritoN, Model model) {
        model.addAttribute("distrito", service.getByDistritoNOrThrow(distritoN));
        return "distritos/detail";
    }
}
