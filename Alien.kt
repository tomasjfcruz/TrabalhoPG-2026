//Ficheiro que contém toda a lógica dos aliens como elemento isolado
import pt.isel.canvas.*

const val ALIEN_MOVE_X = 4
const val ALIEN_MOVE_Y = 20
const val ALIEN_WIDTH = 56
const val ALIEN_HEIGHT = 50

data class Alien (val name: String, val pos: Position, val width: Int, val height: Int)  //data class de o alien como elemento isolado
enum class AlienType(val points: Int) { SQUID(30), CRAB(20), OCTOPUS(10) }

fun Canvas.drawAlien(a: Alien) = drawImage(a.name,a.pos.x, a.pos.y, a.width, a.height)

fun Alien.move(dx: Int, dy: Int): Alien = copy(pos = Position(pos.x + dx, pos.y + dy))

fun Alien.createShot(): Shot {
    val vy = ALIEN_SHOT_MIN_SPEED..ALIEN_SHOT_MAX_SPEED   //velocidade aleatório do tiro defenido no projeto anterior
    //os tiros dos aliens aparecem desde na metade da sua posição x e diretemente abaixo deles na posição y
    return Shot(pos = Position(pos.x + this.width / 2, pos.y + height), vel = Velocity(0, vy.random()), SHOT_WIDTH, SHOT_HEIGHT, RED)
}



