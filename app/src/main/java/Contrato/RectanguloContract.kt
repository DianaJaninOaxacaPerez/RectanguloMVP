package Contrato

interface RectanguloContract {
    interface RectanguloModel{
        fun CalcularArea(lado1: Float, lado2:Float): Float
        fun CalcualrPerimetro(lado1: Float,lado2: Float): Float
        fun CalcularTipoRectangulo(lado1: Float, lado2: Float): String
        fun VerificarRectangulo(lado1: Float, lado2: Float): Boolean
    }
    interface RectanguloPresentar{
        fun CalculaArea(lado1: Float,lado2: Float)
        fun CalculaPerimetro(lado1: Float, lado2: Float)
        fun CalcularTipoRectangulo(lado1: Float,lado2: Float)
    }
    interface RectanguloView{
        //fun ShowMenu()
        fun ShowArea(Area: Float)
        fun ShowPerimetro(Perimetro: Float)
        fun ShowTipo(Tipo: String)
        fun ShowError()
    }
}