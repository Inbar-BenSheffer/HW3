package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	double[] coefficients = {0};
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {

		int degree = this.coefficients.length - 1;
		while (degree > 0 && this.getCoefficient(degree) == 0)
		{
			degree--;
		}

		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n>this.coefficients.length-1)
		{
			return  0;
		}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n<= this.getDegree())
		{
			this.coefficients[n] = c;
			return;
		}


		double[] new_coefficient = new double[n+1];
		for (int i  = 0; i < new_coefficient.length; i++)
		{
			if (i < this.coefficients.length)
			{
				new_coefficient[i] = this.coefficients[i];
			}
			else if (i == n){
				new_coefficient[i] = c;
			}
			else{
				new_coefficient[i] = 0;
			}
		}

		this.coefficients = new_coefficient;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {

		int local_degree = this.getDegree();
		int forien_degree = polynomial.getDegree();
		int min_degree = Math.min(local_degree, forien_degree);
		double[] new_coefficients = new double[Math.max(local_degree, forien_degree)+1];
		
		for (int i = 0; i < new_coefficients.length; i++)
		{
			if (i > min_degree)
			{
				if (i > local_degree)
				{
					new_coefficients[i] = polynomial.getCoefficient(i);
				}
				else
				{
					new_coefficients[i] = this.getCoefficient(i);
				}
			}
			else
			{
				new_coefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
			}
		}


		return new Polynomial(new_coefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] new_coefficients = new double[this.getDegree()+1];
		
		for (int i = 0; i <= this.getDegree(); i++)
		{
			new_coefficients[i] = this.getCoefficient(i)*a;
		}


		return new Polynomial(new_coefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0;

		for (int i = 0; i <= this.getDegree(); i++)
		{
			result += this.getCoefficient(i)*Math.pow(x,i);
		}

		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int degree = this.getDegree();
		if (degree == 0){
			return new Polynomial();
		}

		double[] derivative_coefficients = new double[degree];

		for (int i = 0; i < derivative_coefficients.length; i++)
		{
			derivative_coefficients[i] = (i+1)*this.getCoefficient(i+1);
		}

		return new Polynomial(derivative_coefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial derivative = this.getFirstDerivation();
		return derivative.computePolynomial(x) == 0 && derivative.getFirstDerivation().computePolynomial(x) != 0;
	}
}
