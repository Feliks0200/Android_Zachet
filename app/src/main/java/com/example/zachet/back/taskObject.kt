package com.example.zachet.back

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf

object taskObject {
    val tasks = mutableStateListOf<task>()
    val priorit = mutableStateMapOf<Int, Int>()

    fun getPrioir(id: Int): Int {
        return priorit[id] ?: 1
    }

    fun getChel(id: Int): task {
        return tasks.first { it.id == id }
    }

    fun increase(id: Int) {
        if(getPrioir(id)<10){
            priorit[id] = getPrioir(id) + 1
        }
    }

    fun decrease(id: Int) {
        if (getPrioir(id) > 1) {
            priorit[id] = getPrioir(id) - 1
        }
    }

    fun taskAdd(taskk: task) {
        if (tasks.none { it.id == taskk.id }) {
            tasks.add(taskk)
        }
    }

    fun changePrior(taskk: task) {
        val index = tasks.indexOfFirst { it.id == taskk.id }
        if (index != -1) {
            tasks[index] = task(
                id = taskk.id,
                image = taskk.image,
                name = taskk.name,
                name_Prd = taskk.name_Prd,
                description = taskk.description,
                srok = taskk.srok,
                confirm = taskk.confirm
            )
        }
    }

    fun confirmedPP(taskk: task) {
        val index = tasks.indexOfFirst { it.id == taskk.id }
        if (index != -1) {
            tasks[index] = task(
                id = taskk.id,
                image = taskk.image,
                name = taskk.name,
                name_Prd = taskk.name_Prd,
                description = taskk.description,
                srok = taskk.srok,
                confirm = true
            )
        }
    }
}