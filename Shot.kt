//Ficheiro que desenha, faz a logica de movimentação, verifica se os tiros estão no limite e retira casos passarem dos limites
import pt.isel.canvas.*

const val SHOT_WIDTH = 4
const val SHOT_HEIGHT = 7
data class Velocity(val vx: Int, val vy: Int)
data class Shot(val pos: Position, val vel: Velocity, val width: Int, val height: Int, val color: Int)

//Função que desenha o tiro
fun Canvas.drawShot(sh : Shot){  //sh = shot
    drawRect(sh.pos.x, sh.pos.y, sh.width, sh.height, sh.color)
}

//Função que faz a lógica do movimento dos tiros
fun Shot.move() : Shot {
    val newY = pos.y + vel.vy    //Mover para baixo, ao adicionar a posição y com a velocidade, para cima basta inverter a velocidade
    return copy(pos = Position(pos.x, newY))   //Retornar a nova posição
}

//Função que verifica se os tiros(nave e aliens) não ultrapassaram os limites do Canvas
fun Shot.isInBounds(area : Area) : Boolean {
    return pos.y + height > 0 && pos.y < area.height //Retorna true se ainda tiverem dentro dos limites e false c.c
}

//Função que movimenta todos os tiros e retira-os da lista caso saiem dos limites
fun List<Shot>.moveAll(area : Area) : List<Shot> {
    return this.map {it.move()}.filter { it.isInBounds(area) }  //Coloca todos os tiros a movimentar ao usar o .move e com o filter retira todos os tiros que passaram dos limites, deixando só os que estão na tela
}