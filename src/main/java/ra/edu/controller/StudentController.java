package ra.edu.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.model.entity.Student;

@Controller
@RequestMapping(value = {"/","/student"})
public class StudentController {

    @GetMapping
    public String initInsertStudent(Model model) {
        Student s = new Student();
        model.addAttribute("s",s);
        return "student/insertStudent";
    }

    @PostMapping
    public String insertStudent(@Valid @ModelAttribute("s") Student s, BindingResult result, Model model){
        if(result.hasErrors()){
            //co loi
            model.addAttribute("s",s);
            return "student/insertStudent";
        }else{
            //goi den service de them du lieu Student vao database

            boolean bl = true; //Goi ham cua service de check id da ton tai
                            // Gia su tra ve la true nghia la da ton tai
            if(bl){
                //Gan lai truong loi cho BindingResult de tra ve loi
                result.rejectValue("id","","Id da ton tai!");
                return "student/insertStudent";

            }else{
                //co loi khong insert duoc
                model.addAttribute("error","Insert failed!");
                model.addAttribute("s",s);
                return "student/insertStudent";
            }
        }
    }
}
