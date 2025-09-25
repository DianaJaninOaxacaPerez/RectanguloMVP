package Presentador
import Contrato.RectanguloContract
import com.example.RectanguloMVP.Contract.RectanguloContract
import com.example.RectanguloMVP.Modelo.RectanguloModel
class RectanguloPresenter(private val view: RectanguloContract.RectanguloView): RectanguloContract.RectanguloPresentar {
    private val  model: RectanguloContract.RectanguloModel= RectanguloModel()
    override fun CalculaArea(lado1: Float, lado2: Float) {
        if(model.VerificarRectangulo(lado1,lado2)){
            val area=model.CalcularArea(lado1,lado2)
            view.ShowArea(area)
        }else{
            view.ShowError()
        }
    }

    override fun CalculaPerimetro(lado1: Float, lado2: Float) {
        if(model.VerificarRectangulo(lado1,lado2)){
            val p=model.CalcualrPerimetro(lado1,lado2)
            view.ShowPerimetro(p)
        }else{
            view.ShowError()
        }
    }

    override fun CalcularTipoRectangulo(
        lado1: Float,
        lado2: Float
    ) {
        TODO("Not yet implemented")
        if(model.VerificarRectangulo(lado1,lado2))
        {
            val t=model.CalcularTipoRectangulo(lado1,lado2)
            view.ShowTipo(t)
        }
        else
        {
            view.ShowError()
        }
    }
}