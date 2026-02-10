import { User } from "./user.model";

export interface Task{
    id:number;
    title:string;
    description:string;
    status:'TODO' | 'IN_PROGRESS' | 'DONE';
    assignedTo:User;
    createdBy: User;
}