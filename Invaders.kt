//Ficheiro que contém toda a lógica dos aliens como um grupo(lista)
import pt.isel.canvas.*

const val ROW = 11 // cada linha de aliens tẽm 11 aliens individuais


data class Invaders(val list: List<Alien>, val dx: Int)   //data class de a lista de todos os aliens também tem a direção dos aliens

/*
fun Canvas.drawInvaders(a: Alien): Invaders {
    for (x in 0..<ROW) {

    }

}
 */

fun Invaders.willHitEdge(area: Area): Boolean  {
    val collideLeft = list.any {it.pos.x + dx < 0 }                      //verifica se um dos aliens tocou no canto esquerdo, tem que se verificar se a sua posição mais o seu movimento para esquerda vai tocar no canto
    val collideRight = list.any {it.pos.x + it.width + dx  > area.width} //verifica se um dos aliens tocou no canto direito, tem que se fazer a mesma verificação do movimento feita para a esquerda
    return collideLeft || collideRight
}

//Função que faz a lógica de movimento dos Aliens
fun Invaders.move(area: Area): Invaders {
    val collide = this.willHitEdge(area)
    val stepX = if (collide) 0 else dx              //se o alien colidiu com um dos edges então não anda nada para a esquerda ou direita porque só vai para baixo, c.c. anda normalmente para os lados
    val stepY = if (collide) + ALIEN_MOVE_Y else 0  //se o alien colidiu com um dos edges movem-se todos para baixo 20 pixeis, c.c não se movem para baixo
    val newDX = if (collide) -dx else dx       //se o alien colidiu com um dos edges inverte a direção
    val movedList = list.map { it.move(stepX, stepY) }   //returna a lista com a copia de cada alien a movimentar-se
    return copy(list = movedList, dx = newDX)
}

//não esquecer de colocar depois a condição de ganhar para o jogo não crashar a disparar uma lista vazia
//Escolhe um dos aliens aleatóriamente para disparar
fun Invaders.randomShot(): Shot {
    return list.random().createShot()
}
