import sys


# Cada posición relaciona un símbolo con el que se observa en un espejo.
# Los caracteres ausentes de la tabla no tienen reflejo válido.
MIRROR = dict(zip("AEHIJLMOSTUVWXYZ12358", "A3HILJMO2TUVWXY51SEZ8"))


def main() -> None:
    output = []
    for line in sys.stdin:
        word = line.strip()
        if not word:
            continue

        # Las propiedades son independientes: una cadena puede cumplir ninguna,
        # una sola o ambas.
        palindrome = word == word[::-1]
        mirrored = all(MIRROR.get(word[-1 - i], " ") == char
                       for i, char in enumerate(word))

        if palindrome and mirrored:
            description = "is a mirrored palindrome."
        elif palindrome:
            description = "is a regular palindrome."
        elif mirrored:
            description = "is a mirrored string."
        else:
            description = "is not a palindrome."
        # El salto guardado aquí, más el separador de join, produce la línea
        # vacía obligatoria después de cada respuesta.
        output.append(f"{word} -- {description}\n")

    print("\n".join(output))


if __name__ == "__main__":
    main()
