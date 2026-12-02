//Ficheiro que contém toda a lógica dos aliens como um grupo(lista)

const val ALIEN_MOVE_X = 4
const val ALIEN_MOVE_Y = 20
const val ALIENS_PER_ROW = 11 // Cada linha de aliens tẽm 11 aliens individuais
const val ALIEN_START_Y = 40

//Data class de a lista de todos os aliens, também tem a direção dos aliens
data class Invaders(val list: List<Alien>, val dx: Int)

//Função que cria cada linha de aliens
//Recebe o tipo de alien e a posição inicial do y. Depois cria um map de 11 aliens, cada um ao lado do outro, ao fizer o indice do mapa vezes a largura dos aliens.
fun createRow(type : AlienType, y : Int): List<Alien> {
    return (0..<ALIENS_PER_ROW).map {col -> Alien(type = type, pos = Position(col * ALIEN_WIDTH,y), width = ALIEN_WIDTH, height =  ALIEN_HEIGHT, anim = true) }
}

//Função que controi a lista completa de todos os aliens
fun createInvaders(): Invaders {
    val rowTypes = listOf(AlienType.SQUID, AlienType.SQUID, AlienType.CRAB, AlienType.CRAB, AlienType.OCTOPUS)  //cria uma lista com todos os tipos e quantas vezes aparecem
    val listInvaders = rowTypes.flatMapIndexed { row, type -> createRow(type, ALIEN_START_Y + ALIEN_HEIGHT * row ) }  //flatMApIndexed junta tudo numa unica lista de 55 elementos, cada um com a sua linha e o respetivo type
    return Invaders(list = listInvaders, dx = ALIEN_MOVE_X)
}

//Função que verifica se os aliens vão colidir com os cantos
fun Invaders.willHitEdge(area: Area): Boolean  {
    val collideLeft = list.any {it.pos.x + dx < 0 }                      //Verifica se um dos aliens vai tocar no canto esquerdo, tem que se verificar se a sua posição mais o seu movimento para esquerda vai tocar no canto
    val collideRight = list.any {it.pos.x + it.width + dx  > area.width} //Verifica se um dos aliens vai tocar no canto direito, tem que se fazer a mesma verificação do movimento feita para a esquerda
    return collideLeft || collideRight
}

//Função que faz a lógica de movimento dos Aliens
fun Invaders.move(area: Area): Invaders {
    val collide = this.willHitEdge(area)
    val stepX = if (collide) 0 else dx              //Se o alien colidiu com um dos edges então não anda nada para a esquerda ou direita porque só vai para baixo, c.c. anda normalmente para os lados
    val stepY = if (collide) ALIEN_MOVE_Y else 0  //Se o alien colidiu com um dos edges movem-se todos para baixo 20 pixeis, c.c não se movem para baixo
    val newDX = if (collide) -dx else dx       //Se o alien colidiu com um dos edges inverte a direção
    val movedList = list.map { it.move(stepX, stepY) }   //Retorna a lista com a copia de cada alien a movimentar-se
    return copy(list = movedList, dx = newDX)
}

//Escolhe um dos aliens aleatóriamente para disparar
fun Invaders.randomShot(): Shot {
    return list.random().createShot()
}