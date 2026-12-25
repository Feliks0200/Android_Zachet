package com.example.zachet.back

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf

object taskObject {
    val tasks = mutableStateListOf<task>()
    val priorit = mutableStateMapOf<Int, Int>()

    fun getPrioir(id:Int):Int{
        return priorit[id]?:1
    }
    fun getChel(id:Int): task {
        return tasks[id]
    }
    fun increase(id:Int){
        priorit[id]=getPrioir(id)+1
    }
    fun decrease(id:Int){
        if(getPrioir(id)>1){
            priorit[id]=getPrioir(id)-1
        }
    }

    fun taskAdd(taskk: task){
        if(tasks.none{it.id==taskk.id}){
            tasks.add(taskk)
        }
    }
    fun changePrior(taskk: task){
        if(tasks.none{it.id==taskk.id}){
        }else{
            tasks.remove(taskk)
            val id = taskk.id
            val image=taskk.image
            val name = taskk.name
            val name_Prd = taskk.name_Prd
            val description = taskk.description
            val srok = taskk.srok
            val confrim = taskk.confirm

            val newUserName = task(
                id=id,
                image=image,
                name = name,
                name_Prd = name_Prd,
                description = description,
                srok = srok,
                confirm=confrim
            )
            tasks.add(newUserName)
        }
    }
    fun confirmedPP(taskk: task){
        if(tasks.none{it.id==taskk.id}){
        }else{
            tasks.remove(taskk)
            val id = taskk.id
            val image=taskk.image
            val name = taskk.name
            val name_Prd = taskk.name_Prd
            val description = taskk.description
            val srok = taskk.srok
            val confrim = true

            val newUserName = task(
                id=id,
                image=image,
                name = name,
                name_Prd = name_Prd,
                description = description,
                srok = srok,
                confirm=confrim
            )
            tasks.add(newUserName)
        }
    }
}