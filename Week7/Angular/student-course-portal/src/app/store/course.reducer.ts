import { createReducer, on } from '@ngrx/store';
import * as CourseActions from './course.actions';
import { Course } from '../models/course.model';

export interface CourseState {
  courses: Course[];
}

export const initialState: CourseState = {
  courses: []
};

export const courseReducer = createReducer(
  initialState,

  on(CourseActions.loadCoursesSuccess, (state, { courses }) => ({
    ...state,
    courses
  }))
);