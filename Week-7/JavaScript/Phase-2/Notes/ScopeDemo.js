const company = "Revature";
let employee = "Other Employee";

function outer() {
    const department = "SDET";

    function inner() {
        const employee = "Drew";

        console.log(employee);
        console.log(department);
        console.log(company);
    }

    inner();
}

outer();