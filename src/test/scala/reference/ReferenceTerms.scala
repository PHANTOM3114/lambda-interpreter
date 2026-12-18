package reference

import terms.expressions.*

object ReferenceTerms:
  val x         = Variable("x")
  val y         = Variable("y")
  val z         = Variable("z")
  private val f = Variable("f")
  private val g = Variable("g")
  private val h = Variable("h")
  private val m = Variable("m")
  private val n = Variable("n")
  private val r = Variable("r")
  private val t = Variable("t")
  private val u = Variable("u")

  private def lam(params: Variable*)(body: Expression): Expression =
    params.foldRight(body)(Abstraction.apply)

  private def app(function: Expression, arguments: Expression*): Expression =
    arguments.foldLeft(function)(Application.apply)

  def church(value: Int): Expression =
    val body = (0 until value).foldLeft[Expression](x)((term, _) => app(f, term))
    lam(f, x)(body)

  val identityX         = lam(x)(x)
  private val identityY = lam(y)(y)
  private val selfApply = lam(x)(app(x, x))
  private val k         = lam(x, y)(x)
  private val s         = lam(x, y, z)(app(x, z, app(y, z)))
  private val plus      = lam(m, n, f, x)(app(m, f, app(n, f, x)))

  val ref1  = app(identityX, y)
  val ref3  = app(k, y)
  val ref4  = app(lam(x, y)(app(y, x)), y)
  val ref5  = app(lam(x)(identityX), y)
  val ref6  = lam(x)(app(identityY, x))
  val ref7  = app(x, app(identityY, z))
  val ref8  = app(selfApply, selfApply)
  val ref9  = app(lam(x)(y), ref8)
  val ref10 = app(s, k, k)
  val ref11 = app(plus, church(2), church(2))
  val ref12 = app(lam(f)(app(f, identityX)), identityY)

  private val recur         = lam(x)(app(f, app(x, x)))
  private val fix           = lam(f)(app(recur, recur))
  private val isZero        = lam(n)(app(n, lam(x, t, f)(f), lam(t, f)(t)))
  private val multiply      = lam(m, n, f)(app(m, app(n, f)))
  private val predecessor   = lam(n, f, x)(app(n, lam(g, h)(app(h, app(g, f))), lam(u)(x), lam(u)(u)))
  private val factorialStep = lam(r, n)(app(isZero, n, church(1), app(multiply, n, app(r, app(predecessor, n)))))
  val ref13                 = app(fix, factorialStep, church(3))
