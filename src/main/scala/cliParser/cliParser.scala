package cliParser

import scala.annotation.tailrec

enum Mode:
  case Interactive
  case Batch(input: String, output: String)

case class Options(mode: Mode, maxSteps: Int)

private def parseMaxSteps(value: Option[String]): Either[String, Int] =
  value match
    case None => Right(10000)
    case Some(raw) =>
      raw.toIntOption.filter(_ >= 0).toRight("--max-steps requires a non-negative integer")

@tailrec
private def collectOptions(args: List[String], seen: Map[String, String]): Either[String, Map[String, String]] =
  args match
    case Nil => Right(seen)
    case key :: _ if !Set("--input", "--output", "--max-steps").contains(key) =>
      Left("Unknown argument")
    case key :: _ if seen.contains(key) => Left(s"Duplicate option: $key")
    case key :: value :: rest if value.nonEmpty && !value.startsWith("--") =>
      collectOptions(rest, seen.updated(key, value))
    case key :: _ => Left(s"Missing value for $key")

private def parseMode(options: Map[String, String]): Either[String, Mode] =
  (options.get("--input"), options.get("--output")) match
    case (None, None)                => Right(Mode.Interactive)
    case (Some(input), Some(output)) => Right(Mode.Batch(input, output))
    case _                           => Left("--input and --output must be used together")

def parseArgs(args: Seq[String]): Either[String, Options] =
  for
    options <- collectOptions(args.toList, Map.empty)
    mode    <- parseMode(options)
    limit   <- parseMaxSteps(options.get("--max-steps"))
  yield Options(mode, limit)
