package com.example.rectangulomvp

import com.example.RectanguloMVP.Contract.Rectangulocontract
import com.example.RectanguloMVP.Presentar.cls_RectanguloPresenter
import com.example.RectanguloMVP.View.RectanguloView

fun main(){
    println("Calculadora de Rectangulos")
    val vista= RectanguloView()
    val presenter= RectanguloPresentar(vista)
    vista.setPresenter(presenter)
    vista.inicio()
}