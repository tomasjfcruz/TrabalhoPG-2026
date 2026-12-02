//Ficheiro com a logica do jogo inteiro, junta todas as funcionalidades da nave, dos aliens e dos tiros no jogo em si
import pt.isel.canvas.*

const val WIDTH = 700
const val HEIGHT = 500
const val SHOT_POINTS = 1
const val FRAME_TIME = 15 //70 frames por segundo, 1000 / 70 = 14/15
const val ALIEN_MOVE_INTERVAL = 1000  //O movimento e os tiros dos aliens são criados num intervalo de 1000 ms(1 segundo)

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
    return if (ended()) this    //Se a condição se o jogo acabar for ativada, retorna o jogo sem mudanças para não ser possível disparar mais a nave depois de o jogo acaba
    else copy(ship = ship.fire())
}

//Função que retorna uma copia do jogo com a nave em movimento
fun Game.moveShip(x: Int): Game {
    return if (ended()) this   //Se a condição se o jogo acabar for ativada, retorna o jogo sem mudanças para não ser possível mover mais a nave depois de o jogo acabar
    else copy(ship = ship.boundary(x, area.width))
}

//Função que retorna uma copia do jogo os aliens a disparar
fun Game.alienFire(): Game {
    return if (ended()) this
    else copy(alienShots = alienShots + invaders.randomShot())
}

//Função que retorna uma copia do jogo com os aliens em movimento
fun Game.alienMove(): Game {
    return if (ended()) this
    else copy(invaders = invaders.move(area))
}

//Função que verifica se o jogo acabou
fun Game.ended(): Boolean = over || win

//Função que dita o que acontece em cada frame do jogo, faz a logica da condição de acabar o jogo, faz a logica de apagar os tiros dos aliens, a pontuação e retorna o todos os elementos a movimentarem-se
fun Game.loop(): Game {
    if (ended()) return this
    if (alienShots.any{ it.hitShip(ship) } || invaders.reachShip(ship))   //Se qualquer tiro dos aliens acertar na nave ou os aliens tocarem na nave, o jogo acaba
        return copy(over = true) //Para fazer o jogo "congelar" por completo, retornar o jogo só com o over atualizado a true, assim nada de vai mexer na tela e as outras funções de disparo e movimentção de nave tambem têm checks para não funcionarem mais

    //Movimentação e apagar os tiros e aliens
    val movedShip = ship.moveShots(area)
    val remainingShipShots = movedShip.shots.filter {shipShot -> invaders.list.none { invader -> shipShot.hitAlien(invader) } }  //Uma lista de tiros que não acertam nos aliens. Isto faz com que o tiro apague logo quando toca num alien, pois o filter ativa e remove logo o tiro que deu false no none(já que tocou num alien)
    val movedAlienShot = alienShots.moveAll(area)
    val remainingAlienShots = movedAlienShot.filter{alienShot -> movedShip.shots.none {shipShot -> shipShot.hitShot(alienShot)}} //Apaga todos os tiros dos aliens acertados pela nave, ao filtrar qualquer tiro que foi acertado, ou seja deixando todos os outros
    val aliveInvaders = invaders.list.filter { invader -> movedShip.shots.none {shipShot -> shipShot.hitAlien(invader)}}  //Apaga os aliens que foram acertados pelo tiro da nave
    val remainingInvaders = invaders.copy(list = aliveInvaders)

    //Score/points/pontuação
    val shotPoints = movedAlienShot.size - remainingAlienShots.size   //Subtrai o numero de tiros na tela com o numero de tiros apagados, cada um vale 1 ponto (ao multiplcar por SHOT_POINTS que é 1)
    val destroyedAliens = invaders.list.filter {it !in aliveInvaders}   //Uma lista de todos os aliens destruidos, neste caso todos os alins que já forem tirados da lista dos aliens vivos(naõ tocados pelo tiro)
    val destroyedAliensPoints = destroyedAliens.sumOf { alien -> alien.type.points }   //Usar o sumOf para fazer a soma total de todos os tipos de aliens destruidos

    //Se a lista de Aliens estiver vazia, significa que não existem mais aliens no jogo então o jogador ganha.
    //Está no ultimo copy pois assim o jogo acaba logo quando não existe mais aliens, e faz tudo no mesmo "passo" onde também apaga os aliens, assim não pode crashar pois o win nunca está a falso e a lista está vazia.
    return copy(ship = movedShip.copy(shots = remainingShipShots), alienShots = remainingAlienShots, invaders = remainingInvaders, points = points + destroyedAliensPoints + shotPoints * SHOT_POINTS, win = aliveInvaders.isEmpty())

}