package begin.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/api")
public class BankLockerApi {
    @Autowired
    private BankLockerService service;

    @GetMapping("/locker/form")
    public String showInsuranceForm(Model model) {
        model.addAttribute("obj", new BankLocker());
        return "createLocker";
    }

    @GetMapping({ "/locker", "/locker/" })
    public String ShowLockers(Model model, @RequestParam(required = false) String status,
            @RequestParam(required = false) String customerName) {

        model.addAttribute("lockers", service.getFilteredLockers(status, customerName));
        return "displayLockers";
    }

    @GetMapping("/locker/edit/{id}")
    public String getLockerWithId(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        BankLocker locker = service.getLockerById(id);

        if (locker != null) {
            model.addAttribute("mode", "edit");
            model.addAttribute("obj", locker);
            return "createLocker";
        } else {
            redirectAttributes.addFlashAttribute("lockers", service.getAllLockers());
            redirectAttributes.addFlashAttribute("error", "Locker not found with id: " + id);
            return "redirect:/api/locker";
        }

    }

    @PostMapping("/locker/add")
    public String addInsurance(BankLocker ins, RedirectAttributes redirectAttributes) {
        Boolean isUpdate = ins.getId() != null;
        BankLocker data = service.implementSave(ins);
        if (data != null) {
            if (isUpdate) {
                redirectAttributes.addFlashAttribute("data", "Locker updated with id: " + data.getId());
            } else {
                redirectAttributes.addFlashAttribute("data", "Locker created with id: " + data.getId());
            }
            return "redirect:/api/locker";

        } else {
            redirectAttributes.addFlashAttribute("msg", "Locker creation failed");
            return "redirect:/api/locker/form";

        }
    }

    @PostMapping("/locker/delete/{id}")
    public String deleteLocker(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        service.deleteLocker(id);
        redirectAttributes.addFlashAttribute("msg", id);
        return "redirect:/api/locker";
    }
}
