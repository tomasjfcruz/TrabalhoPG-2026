//Ficheiro com a logica do jogo inteiro, junta todas as funcionalidades da nave e dos tiros no jogo em si
import pt.isel.canvas.*

const val WIDTH = 700
const val HEIGHT = 500
const val FRAME_TIME = 15 //70 frames por segundo, 1000 / 70 = 14/15
const val ALIEN_MOVE_INTERVAL = 1000  //os tiros dos aliens são criados num intervalo de 1000 ms(1 segundo)

data class Area (val width: Int, val height: Int)

data class Game(
    val area: Area,
    val alienShots: List<Shot>,
    val ship: SpaceShip,
    val invaders: Invaders,
    val points : Int,
    val over: Boolean,
    val win: Boolean
)

//Funçao que retorna uma copia do jogo com a nave a disparar
fun Game.fire(): Game {
    return if (over || win) this //se a condição se o jogo acabar for ativada, retorna o jogo sem mudanças para não ser possível disparar mais a nave depois de o jogo acaba
    else copy(ship = ship.fire())
}

//Função que retorna uma copia do jogo com a nave em movimento
fun Game.moveShip(x: Int): Game {
    return if (over || win) this   //se a condição se o jogo acabar for ativada, retorna o jogo sem mudanças para não ser possível mover mais a nave depois de o jogo acaba
    else copy(ship = ship.boundary(x, area.width))
}

//
fun Game.alienFire(): Game {
    return if (over || win) this
    else copy(alienShots = alienShots + invaders.randomShot())
}


fun Game.alienMove(): Game {
    return if (over || win ) this
    else copy(invaders = invaders.move(area))
}


//Função que dita o que acontece em cada frame do jogo, faz a logica da condição de acabar o jogo, faz a logica de apagar os tiros dos aliens, e retorna o todos os elementos a movimentarem-se
fun Game.loop(): Game {
    if (over || win) return this
    if (alienShots.any{ it.hitShip(ship) } || invaders.reachShip(ship))   //se qualquer tiro dos aliens acertar na nave, o jogo acaba
        return copy(over = true) //para fazer o jogo "congelar" por completo, retornar o jogo só com o over atualizado a true, assim nada de vai mexer na tela e as outras funções de disparo e movimentção de nave tambem têm checks para não funcionarem mais
    //adicionar o score aqui




    val movedShip = ship.moveShots(area)
    val remainingShipShots = movedShip.shots.filter {shipShot -> invaders.list.none { invader -> shipShot.hitAlien(invader) } }  //uma lista de tiros que não acertam nos aliens. Isto faz com que o tiro apague logo quando toca num alien, pois o filter ativa e remove logo o tiro que deu false no none(já que tocou num alien)
    val movedAlienShot = alienShots.moveAll(area)
    val remainingAlienShots = movedAlienShot.filter{alienShot -> movedShip.shots.none {shipShot -> shipShot.hitShot(alienShot)}} //apaga todos os tiros dos aliens acertados pela nave, ao filtrar qualquer tiro que foi acertado, ou seja deixando todos os outros
    val aliveInvaders = invaders.list.filter { invader -> movedShip.shots.none {shipShot -> shipShot.hitAlien(invader)}}
    val remainingInvaders = invaders.copy(list = aliveInvaders)
    return copy(ship = movedShip.copy(shots = remainingShipShots), alienShots = remainingAlienShots, invaders = remainingInvaders, win = aliveInvaders.isEmpty())
    //se a lista de Aliens estiver vazia, significa que não existem mais aliens no jogo então o jogador ganha.
    //Está no ultimo copy pois assim o jogo acaba logo quando não existe mais aliens, e faz tudo no mesmo "passo" onde também apaga os aliens, assim não pode crashar pois o win nunca está a falso e a lista está vazia.
}

fun main() {
    onStart {
        val area = Area(WIDTH, HEIGHT)
        val arena = Canvas(area.width, area.height, BLACK)
        val alien = Alien("invaders|0,0,112,80", pos = Position(arena.width / 2, arena.height - 450), width = ALIEN_WIDTH, height = ALIEN_HEIGHT)
        var game = Game(
            area = area,
            alienShots = emptyList(),
            ship = SpaceShip(name = "spaceship", pos = Position(arena.width / 2, SHIP_POS_Y), width = SHIP_WIDTH, height = SHIP_HEIGHT, shots = emptyList()),
            invaders = Invaders(list = listOf(alien), dx = ALIEN_MOVE_X),
            points = 0,
            over = false,
            win = false)
        arena.onMouseDown {
            game = game.fire()
        }
        arena.onKeyPressed { ke ->
            if (ke.char == ' ')  //disparar só quando clicar na barra de espaço
                game = game.fire()
        }
        arena.onMouseMove { me ->
            game = game.moveShip(me.x)
        }
        arena.onTimeProgress(ALIEN_MOVE_INTERVAL) {
            game = game.alienFire()
            game = game.alienMove()
        }
        arena.onTimeProgress(FRAME_TIME) {
            game = game.loop()
            arena.drawGame(game)
        }
    }
    onFinish { }
}
