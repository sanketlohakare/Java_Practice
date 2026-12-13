class Circle{


	public static void main(String[] args) {
		
		// radius of a circle and find its diameter, circumference and area.

//radius of a circle 
		int d= 8;
		float r=3;
		float  radius = d/2.0f;

		// Diamter
		float Diamter= 2*r;

		// Circumference
		float Circumference= 2*3.14f * r;

		//Area
		 float area =3.14f * r * r;

		System.out.println("Radius of circle is " + radius);
		System.out.println("Diamter of circle is " + Diamter);
		System.out.println("Circumference of circle is " + Circumference);
		System.out.println("Area of circle is " + area);

	}
}