package com.hase.cleaning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hase.cleaning.dto.UserCreateForm;
import com.hase.cleaning.dto.UserEditForm;
import com.hase.cleaning.entity.User;
import com.hase.cleaning.entity.User.Role;
import com.hase.cleaning.service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    @Autowired
    private UserService userService;

    // ユーザー一覧
    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userService.findByRole(Role.USER));
        return "admin/users"; // HTMLファイル
    }
    
    // 新規アカウント作成
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("user", new User());
        return "admin/user-create";
    }

    // 新規アカウント保存
    @PostMapping("/create")
    public String create(@Valid @ModelAttribute UserCreateForm form,
    					BindingResult result,
    					Model model) {

        // バリデーションエラーがあれば戻す
        if (result.hasErrors()) {
            return "admin/user-create";
        }

        // ★ 重複チェック
        if (userService.existsByUsername(form.getUsername())) {
            result.rejectValue("username", "error.username", "このユーザー名は既に使われています");
            return "admin/user-create";
        }        
        
        userService.create(form);
        return "redirect:/admin/users";
    }

    // アカウント編集
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {

    	User user = userService.findById(id);

        UserEditForm form = new UserEditForm();
        form.setUsername(user.getUsername());
        form.setEmail(user.getEmail());
        form.setClientName(user.getClientName());

        model.addAttribute("userEditForm", form);
        model.addAttribute("id", id);

        return "admin/user-edit";
    }

    // アカウント編集保存
    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
    					@Valid @ModelAttribute UserEditForm form,
    					BindingResult result,
    					Model model) {

    	// パスワードは入力された時だけチェック
    	if (form.getPassword() != null && !form.getPassword().isEmpty()) {
    	    if (form.getPassword().length() < 3 || form.getPassword().length() > 20) {
    	        result.rejectValue("password", "error.password", "3〜20文字で入力してください");
    	    }
    	}
    	if (result.hasErrors()) {
            model.addAttribute("userEditForm", form);
            model.addAttribute("id", id);
    	    return "admin/user-edit";
    	}

        userService.edit(id, form);
        return "redirect:/admin/users";
    }
    
    // アカウント削除
    @GetMapping("/delete/{id}")
    // TODO: 物理削除はしないと思う
    public String delete(@PathVariable Long id) {	
        userService.delete(id);
        return "redirect:/admin/users";
    }    
    
}