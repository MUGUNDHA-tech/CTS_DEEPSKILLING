import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CourseService } from '../../services/course.service';
import { CourseCard } from '../../components/course-card/course-card';
import { Course } from '../../models/course.model';

@Component({
  selector:'app-course-list',
  standalone:true,
  imports:[
    CommonModule,
    CourseCard
  ],
  templateUrl:'./course-list.html',
  styleUrl:'./course-list.css'
})

export class CourseList{

courseService=inject(CourseService);

courses:Course[]=[];

ngOnInit(){

this.courseService.getCourses()

.subscribe(data=>{

this.courses=data;

});

}

}