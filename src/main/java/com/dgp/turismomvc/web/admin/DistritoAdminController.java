package com.dgp.turismomvc.web.admin;

import com.dgp.turismomvc.service.DistritoService;
import com.dgp.turismomvc.web.dto.DistritoForm;
import jakarta.validation.Valid;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * CRUD admin de distritos.
 */
@Controller
@RequestMapping("/admin/distritos")
public class DistritoAdminController {

    private final DistritoService service;

    public DistritoAdminController(DistritoService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("distritos", service.listAll());
        return "admin/distritos/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("mode", "create");
        model.addAttribute("distritoForm", defaultForm());
        return "admin/distritos/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("distritoForm") DistritoForm form,
                         BindingResult br,
                         Model model,
                         RedirectAttributes ra) {

        if (br.hasErrors()) {
            model.addAttribute("mode", "create");
            return "admin/distritos/form";
        }

        try {
            service.createFromForm(form);
            ra.addFlashAttribute("success", "Distrito creado correctamente.");
            return "redirect:/admin/distritos";
        } catch (DuplicateKeyException ex) {
            br.rejectValue("distritoN", "duplicate", "Ya existe un distrito con ese número.");
            model.addAttribute("mode", "create");
            return "admin/distritos/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable String id, Model model) {
        var d = service.getByIdOrThrow(id);
        model.addAttribute("mode", "edit");
        model.addAttribute("distritoId", id);
        model.addAttribute("distritoForm", service.toForm(d));
        return "admin/distritos/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable String id,
                         @Valid @ModelAttribute("distritoForm") DistritoForm form,
                         BindingResult br,
                         Model model,
                         RedirectAttributes ra) {

        if (br.hasErrors()) {
            model.addAttribute("mode", "edit");
            model.addAttribute("distritoId", id);
            return "admin/distritos/form";
        }

        service.updateFromForm(id, form);
        ra.addFlashAttribute("success", "Distrito actualizado correctamente.");
        return "redirect:/admin/distritos";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes ra) {
        service.deleteById(id);
        ra.addFlashAttribute("success", "Distrito eliminado correctamente.");
        return "redirect:/admin/distritos";
    }

    private static DistritoForm defaultForm() {
        DistritoForm f = new DistritoForm();
        f.setProvincia("Málaga");
        f.setPoblacion(0);
        return f;
    }
}
