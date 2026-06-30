package com.worldtigersquad.controller;

import com.worldtigersquad.model.Member;
import com.worldtigersquad.model.WorkoutPlan;
import com.worldtigersquad.service.MemberService;
import com.worldtigersquad.service.WorkoutPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/member")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MemberController {

    private final MemberService memberService;
    private final WorkoutPlanService workoutPlanService;

    @PostMapping("/create")
    public ResponseEntity<Member> createMember(@RequestBody Member member) {
        return ResponseEntity.ok(memberService.createMember(member));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Member> getMember(@PathVariable Long id) {
        return memberService.getMemberById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-username/{username}")
    public ResponseEntity<Member> getMemberByUsername(@PathVariable String username) {
        return memberService.getMemberByUsername(username)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id,
                                               @RequestBody Member member) {
        member.setId(id);
        return ResponseEntity.ok(memberService.updateMember(member));
    }

    @GetMapping("/{id}/workouts")
    public ResponseEntity<List<WorkoutPlan>> getMemberWorkouts(@PathVariable Long id) {
        return ResponseEntity.ok(workoutPlanService.getWorkoutPlansByMemberId(id));
    }
}