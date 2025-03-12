using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace ConsoleApp5
{
    class Program
    {


        static void Main(string[] args)
        {
            int NumTeams = 5;
            string[] HomeTeams = new string[NumTeams];
            string[] AwayTeams = new string[NumTeams];
            decimal[] TotalAveGoals = new decimal[NumTeams];
            decimal[] scored = new decimal[9];
            decimal[] Concided = new decimal[9];
            decimal[] ScoredSum = new decimal[1];
            decimal[] ConcidedSum = new decimal[1];
           
            /*Console.WriteLine("How Many teams your want to enter");
            string InputNumTeams = Console.ReadLine();
            bool isNumTeams = int.TryParse(InputNumTeams, out NumTeams);
            if (isNumTeams)
            {
               
            }
            else
            {
                Console.WriteLine("Invalid number");
            }*/
            for (int v = 0; v < NumTeams; v++)
            {
                Console.Write("Enter name of the homeTeam: ");
                HomeTeams[v] = Console.ReadLine();
                //Console.WriteLine();
                Console.Write("Enter the name of the away team: ");
                AwayTeams[v] = Console.ReadLine();
                Console.WriteLine();
            }
            Console.WriteLine("You have to enter the previous ten games they played on the same league(No other tournaments");
            String[] side = { "Home", "Away" };

            for (int q = 0; q < NumTeams; q++)
            {
                Console.WriteLine($"The score will be for {HomeTeams[q]} vs {AwayTeams[q]}");
                for (int a = 0; a < 1; a++)
                {
                    Console.WriteLine();
                    Console.WriteLine($"for {side[a]}");
                    for (int e = 0; e < 9; e++)
                    {
                        Console.WriteLine();
                        Console.Write("Enter the goals the scored: ");
                        scored[e] = Convert.ToDecimal(Console.ReadLine());
                        Console.Write("Enter the goals they concided: ");
                        Concided[e] = Convert.ToDecimal(Console.ReadLine()); 
                    }
                    for (int w=0;w<9;w++)
                    {
                        ScoredSum[a] +=scored[w];
                        ConcidedSum[a] += Concided[w];
                    }
                }
                TotalAveGoals[q] = ((ScoredSum[0]/9)+ (ScoredSum[1] / 9) + (ConcidedSum[0] / 9) + (ConcidedSum[1]/9));



            }

            for (int v = 0; v < NumTeams; v++)
            {
                Console.WriteLine($" {HomeTeams[v]} vs {AwayTeams[v]}");
                Console.WriteLine($"Average score is:  {TotalAveGoals[v]}");
                Console.WriteLine();
            }
        }
    }
}

