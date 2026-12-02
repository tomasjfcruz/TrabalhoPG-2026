//Ficheiro que contém toda a lógica dos aliens como elemento isolado
import pt.isel.canvas.*

const val ALIEN_WIDTH = 56
const val ALIEN_HEIGHT = 50
const val ALIEN_SHOT_MIN_SPEED = 1
const val ALIEN_SHOT_MAX_SPEED = 4
const val ALIEN_IMG_WIDTH = 112
const val ALIEN_IMG_HEIGHT = 80

//Data class de o alien como elemento isolado
//Tem um boolean da animação do alien, basta inverter este boolean para ir trocando de posição de imagem (para simular a animação de mover)
data class Alien (val type: AlienType, val pos: Position, val width: Int, val height: Int, val anim: Boolean)
enum class AlienType(val points: Int, val imgRow: Int) { SQUID(30,0), CRAB(20,1), OCTOPUS(10,2) }

//Função que desenha o alien, toma em consideração a sua posição x(que diz o estado de animação) e a posição y que indica o seu tipo
fun Canvas.drawAlien(a: Alien) {
    val x = if (a.anim) 0 else ALIEN_IMG_WIDTH  //escolhe o x da imagem(a animação), true se estiver na animação "esquerda"(esta esquerda refere-se ao png dos aliens) e false se estiver na direita(mesma lógica)
    val y = a.type.imgRow * ALIEN_IMG_HEIGHT   //escolhe o tipo do alien a desenhar, o squid está na linha 0, o crab na 1 e o octupus na 2. Fazer a multiplicação com a altura do alien pois estao todos diretamente abaixo dos outros
    drawImage("invaders|$x,$y,$ALIEN_IMG_WIDTH,$ALIEN_IMG_HEIGHT",a.pos.x, a.pos.y, a.width, a.height)
}

//Função de movimento dos Aliens
//Vai alterando o boolean de animação a cada movimento, assim troca de "pose"(troca de imagem) a cada movimento, simulando a animação de andar
fun Alien.move(dx: Int, dy: Int): Alien = copy(pos = Position(pos.x + dx, pos.y + dy), anim = !anim)

//Função que cria os tiros dos aliens
fun Alien.createShot(): Shot {
    val speedRange = ALIEN_SHOT_MIN_SPEED..ALIEN_SHOT_MAX_SPEED   //velocidade aleatória do tiro defenido no projeto anterior
    //os tiros dos aliens aparecem na metade da sua posição x e diratemente abaixo deles na posição y
    return Shot(pos = Position(pos.x + this.width / 2, pos.y + height), vel = Velocity(0, speedRange.random()), SHOT_WIDTH, SHOT_HEIGHT, RED)
}