//Este ficheiro desenha a nave, movimenta a nave com o mouse sem passar dos limites e faz a nave disparar com o movimento dos tiros
import pt.isel.canvas.*

const val SHIP_WIDTH = 50
const val SHIP_HEIGHT = 30
const val SHIP_POS_Y = 420
const val SHIP_SHOT_SPEED = 4
data class Position(val x: Int, val y: Int)     //Data class de uma posição generica
data class SpaceShip(val name: String, val pos: Position, val width: Int, val height: Int, val shots : List<Shot>)  //Data class da nave

//Função para desenhar a nave
fun Canvas.drawShip(s: SpaceShip) {     //s de ship
    drawImage(s.name, s.pos.x, s.pos.y, s.width, s.height)  //Desenhar a nave principal de acordo com o enunciado
}

//Função para a nave não passar dos limites do Canvas
fun SpaceShip.boundary(mouseX: Int, maxWidth: Int): SpaceShip {    //maxWidth = 700
    val maxX = maxWidth - this.width                //Valor máximo que a nave pode ir até não passar do ecrã é o maximo do Canvas menos o seu tamanho
    return copy(pos = Position(mouseX.coerceIn(0,maxX),this.pos.y))   //CoerceIn faz com que se o valor for menor que o minimo(0) retorna o minimo, faz o mesmo para o maximo(maxX) ou retorna o valor em si
}

//Função que faz a nave disparar, verifica também se realmente pode disparar
fun SpaceShip.fire() : SpaceShip  {
    //O tiro tem que aparecer na metade da posição x da nave e em cima dela
    val shipShot = Shot(pos = Position(pos.x + this.width / 2,pos.y - SHOT_HEIGHT), vel = Velocity(0, -SHIP_SHOT_SPEED), width = SHOT_WIDTH, height = SHOT_HEIGHT, color = WHITE)
    return if (shots.isEmpty())  //Se a lista de tiros está vazia, pode-se criar um tiro
        copy(shots = shots + shipShot)  //Returnar uma copia da nave com um tiro adicionado na lista de tiros
    else this //Se a lista de tiros não estiver vazia, significa que está um tiro em jogo então não se pode disparar, por isso retorna a nave sem mudanças
}

//Função que coloca todas as função de logica de movimento e retirar dos limites, na lista de tiros da nave para ela poder disparar corretamente
fun SpaceShip.moveShots(area: Area): SpaceShip {
    return copy(shots = shots.moveAll(area))
}