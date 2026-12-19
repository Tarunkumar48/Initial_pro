// Develop a student grade calculator using ES6 features arrow functions, template literals, and destructuring.and spread operators.


// Arrow function with destructuring + spread
const calculateGrade = ([...scores]) => {
    
    // Destructure first three subjects, rest go into others
    const [math, science, english, ...others] = scores;

    // Spread operator to combine all subjects
    const allScores = [math, science, english, ...others];

    // Calculate average
    const average = allScores.reduce((sum, s) => sum + s, 0) / allScores.length;

    // Decide grade
    let grade;  
    if (average >= 90) grade = "A";
    else if (average >= 80) grade = "B";
    else if (average >= 70) grade = "C";
    else if (average >= 60) grade = "D";
    else grade = "F";

    // Template literal for output
    return `Average Score: ${average.toFixed(2)} is Grade: ${grade}`;
};

// Example usage
console.log(calculateGrade([95, 88, 92]));       // A
console.log(calculateGrade([75, 70, 72, 68]));   // C
console.log(calculateGrade([55, 60, 58]));       // F
