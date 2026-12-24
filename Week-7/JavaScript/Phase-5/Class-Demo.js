class LoginPage {
    constructor(page) {
        this.page = page;

        this.url = "/login";
    }
}

const loginPage = new LoginPage("https://dummyjson.com");

console.log(`Type of 'LoginPage': ${typeof LoginPage}\nType of 'loginPage': ${typeof loginPage}`);