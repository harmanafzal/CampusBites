import React from "react";
const courses = ["DS", "AI", "Web", "MAD"];
export default function app() {
  return (
    <form>
      <label>name</label>
      <input
        type="name"
        value={form.name}
        onChange={handleChange}
        placeholder="Enter Your Name: "
        required
      />
      <label>Email</label>
      <input
        type="mail"
        value={form.mail}
        onChange={handleChange}
        placeholder="Enter Your Name: "
        required
      />

      <label>Phone</label>
      <input
        type="tel"
        value={form.tel}
        onChange={handleChange}
        placeholder="Enter Your Phone: "
        required
      />
      <select name="course" value={form.course} onChange={handleChange}>
        <option>BBA</option>
        <option>CS</option>
        <option>WEB</option>
      </select>
    </form>
  );
}
