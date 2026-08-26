import re
import sys


# La gramática del enunciado es regular: sus reglas recursivas solo expresan
# repeticiones. Construimos el patrón desde las unidades más pequeñas hasta
# STATEMENT para que cada variable refleje directamente una producción.
NOUN = r"(?:tom|jerry|goofy|mickey|jimmy|dog|cat|mouse)"
ACTOR = rf"(?:(?:a|the) )?{NOUN}"
ACTIVE_LIST = rf"{ACTOR}(?: and {ACTOR})*"
VERB = r"(?:hate|love|know|like)s?"
ACTION = rf"{ACTIVE_LIST} {VERB} {ACTIVE_LIST}"
# Los anclajes impiden aceptar una oración que solo contenga un fragmento válido.
STATEMENT = re.compile(rf"^{ACTION}(?:, {ACTION})*$")


def main() -> None:
    # Cada renglón es un caso independiente y la entrada termina en EOF.
    for line in sys.stdin:
        riddle = line.rstrip("\n\r")
        print("YES I WILL" if STATEMENT.fullmatch(riddle) else "NO I WON'T")


if __name__ == "__main__":
    main()
