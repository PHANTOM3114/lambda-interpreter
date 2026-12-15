package cliParser

import java.io.{BufferedReader, InputStreamReader}
import java.nio.charset.StandardCharsets.UTF_8
import scala.annotation.tailrec
import scala.util.Try

object Interactive:

  def run(processLine: String => String): Either[String, Unit] =
    val input = new BufferedReader(new InputStreamReader(System.in, UTF_8))

    @tailrec
    def loop(): Either[String, Unit] =
      Try(Option(input.readLine())).toEither match
        case Left(_)                      => Left("Cannot read standard input")
        case Right(None | Some(":quit")) => Right(())
        case Right(Some(line)) =>
          println(processLine(line))
          Console.out.flush()
          loop()

    loop()
