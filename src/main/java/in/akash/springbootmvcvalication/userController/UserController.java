package in.akash.springbootmvcvalication.userController;

import in.akash.springbootmvcvalication.model.User;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @GetMapping(value = "/")
    public String index()
    {
        return "index";
    }


    @GetMapping(value = "/user-form")
    public String userForm(Model model)
    {
        model.addAttribute("user", new User());
        return "user-form";
    }

    @PostMapping(value = "/register")
    public String register(@Valid @ModelAttribute("user")User user, BindingResult result)
    {
        if(result.hasErrors())
        {
            return "user-form";
        }
        else {
            return "welcome";
        }
    }
}
