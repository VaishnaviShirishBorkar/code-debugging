import luigi

# Task 1: Ensure input.txt exists (or generate it)
class GenerateInput(luigi.Task):
    input_file = luigi.Parameter(default='input.txt')
    n = luigi.IntParameter(default=10)  # number of random numbers

    def output(self):
        return luigi.LocalTarget(self.input_file)

    def run(self):
        import random
        with open(self.input_file, 'w') as f:
            for _ in range(self.n):
                f.write(f"{random.randint(0, 99)}\n")
        print(f"Generated {self.input_file} with {self.n} random numbers.")

# Task 2: Square numbers
class SquareNumbers(luigi.Task):
    input_file = luigi.Parameter(default='input.txt')
    output_file = luigi.Parameter(default='squared.txt')

    def requires(self):
        return GenerateInput(input_file=self.input_file)

    def output(self):
        return luigi.LocalTarget(self.output_file)

    def run(self):
        with open(self.input_file, 'r') as f:
            numbers = [int(line.strip()) for line in f]

        squared = [n ** 2 for n in numbers]

        with open(self.output_file, 'w') as f:
            for n in squared:
                f.write(f"{n}\n")

        print(f"Squared numbers saved to {self.output_file}.")

# Task 3: Sum squared numbers
class SumSquares(luigi.Task):
    input_file = luigi.Parameter(default='squared.txt')
    output_file = luigi.Parameter(default='sum.txt')

    def requires(self):
        return SquareNumbers(output_file=self.input_file)

    def output(self):
        return luigi.LocalTarget(self.output_file)

    def run(self):
        with open(self.input_file, 'r') as f:
            numbers = [int(line.strip()) for line in f]

        total = sum(numbers)

        with open(self.output_file, 'w') as f:
            f.write(str(total))

        print(f"Sum of squared numbers ({total}) saved to {self.output_file}.")

# Run the workflow
if __name__ == "__main__":
    luigi.build([SumSquares()], local_scheduler=True)
