package cliParser

import evaluation.Processing
import java.nio.charset.StandardCharsets.UTF_8
import java.nio.file.{Files, Path}
import scala.util.{Try, Using}

object Batch:

  def packetHandler(input: String, output: String, maxSteps: Int): Either[String, String] =
    Try {
      val source = Path.of(input).toAbsolutePath
      val target = Path.of(output).toAbsolutePath
      if Files.exists(target) && Files.isSameFile(source, target) then Left("Input and output must be different files")
      else
        val text = Files.readString(source, UTF_8)
        Using(Files.newBufferedWriter(target, UTF_8))(writer =>
          val result = Processing.batch(maxSteps, text)
          writer.write(result)
          result.linesIterator.size
        ).toEither.left
          .map(_ => s"Cannot write output file: $target")
          .map(count => s"Output file written successfully: $target (from $source, $count lines)")
    }.toEither.left.map(_ => "Invalid file path or unreadable input file").flatten
