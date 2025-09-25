package com.example.RectanguloMVP.Modelo
import Contrato.RectanguloContract
import com.example.RectanguloMVP.Contract.RectanguloContract
import kotlin.math.sqrt
class RectanguloModel: RectanguloContract.RectanguloModel {
    override fun CalcularArea(lado1: Float, lado2: Float): Float {
        val area: Float= (lado1*lado2)
        return area

        TODO("Not yet implemented")
    }

    override fun CalcualrPerimetro(lado1: Float, lado2: Float): Float {
        return 2 * (lado1+lado2)
        TODO("Not yet implemented")
    }

    override fun CalcularTipoRectangulo(lado1: Float, lado2: Float): String {
        if(lado1==lado2)
            return "Cuadrado..."
        else
            return "Rectangulo..."
        TODO("Not yet implemented")
    }

    override fun VerificarRectangulo(lado1: Float, lado2: Float): Boolean {
        if(lado1>0 && lado2>0)
            return true
        else
            return false
        TODO("Not yet implemented")
    }

}