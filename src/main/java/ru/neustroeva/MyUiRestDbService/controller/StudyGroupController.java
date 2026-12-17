package ru.neustroeva.MyUiRestDbService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import ru.neustroeva.MyUiRestDbService.dao.StudyGroupRepository;
import ru.neustroeva.MyUiRestDbService.entity.StudyGroup;


@Controller
public class StudyGroupController {

    private final StudyGroupRepository groupRepository;

    @Autowired
    public StudyGroupController(StudyGroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @GetMapping("/groups")
    public ModelAndView getAllGroups() {
        ModelAndView mav = new ModelAndView("list-groups");
        mav.addObject("groups", groupRepository.findAll());
        return mav;
    }

    @GetMapping("/addGroupForm")
    public ModelAndView addGroupForm() {
        ModelAndView mav = new ModelAndView("add-group-form");
        mav.addObject("group", new StudyGroup());
        return mav;
    }

    @PostMapping("/saveGroup")
    public RedirectView saveGroup(@ModelAttribute("group") StudyGroup group) {
        groupRepository.save(group);
        return new RedirectView("/groups");
    }

    @GetMapping("/showGroupUpdateForm")
    public ModelAndView showGroupUpdateForm(@RequestParam Long groupId) {
        ModelAndView mav = new ModelAndView("add-group-form");
        mav.addObject("group", groupRepository.findById(groupId).orElse(new StudyGroup()));
        return mav;
    }

    @GetMapping("/deleteGroup")
    public RedirectView deleteGroup(@RequestParam Long groupId) {
        groupRepository.deleteById(groupId);
        return new RedirectView("/groups");
    }
}