object DataValidator {
  // TODO: add more validation rules
  def validate(data: Map[String, String]): Map[String, String] = {
    val errors = new mutable.HashMap[String, String]()
    data.foreach { case (field, value) =>
      if (value.isEmpty) {
        errors.put(field, "Field cannot be empty")
      } else if (field.toLowerCase == "email" && !isValidEmail(value)) {
        errors.put(field, "Invalid email format")
      } else if (field.toLowerCase == "phone" && !isValidPhone(value)) {
        errors.put(field, "Invalid phone number format")
      }
    }
    if (errors.isEmpty) {
      println("Data is valid")
      data
    } else {
      println("Validation errors:")
      errors.foreach { case (field, error) => println(s"$field: $error") }
      data
    }
  }

  private def isValidEmail(email: String): Boolean = {
    // simple email validation, may not cover all cases
    email.contains('@') && email.contains('.')
  }

  private def isValidPhone(phone: String): Boolean = {
    // simple phone number validation, may not cover all cases
    phone.matches("^\\d{3}-\\d{3}-\\d{4}$")
  }
}