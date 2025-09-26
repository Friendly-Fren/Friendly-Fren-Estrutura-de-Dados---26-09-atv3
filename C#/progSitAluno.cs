using System;

class progSitAluno
{
    static void Main()
    {
        Console.Write("Digite a nota do aluno: ");
        double nota;
        if (double.TryParse(Console.ReadLine(), out nota))
        {
            if (nota <= 5)
            {
                Console.WriteLine("Reprovado");
            }
            else if (nota <= 6)
            {
                Console.WriteLine("Recuperação");
            }
            else
            {
                Console.WriteLine("Aprovado");
            }
        }
        else
        {
            Console.WriteLine("Nota inválida.");
        }
    }
}