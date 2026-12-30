import type { Locator, Page } from "@playwright/test";

export class WikiHomePOM {
    private readonly url: string = "https://www.wikipedia.org";

    private englishLink: Locator;
    private searchInput: Locator;
    private searchButton: Locator;

    // Putting the access modifier in front of the parameter tells our app to make that value a property of the Object that shares the name of the parameter
    constructor(private page: Page) {
        this.englishLink = this.page.getByRole("link", { name: "English 7,275,000+ articles" });
        this.searchInput = this.page.getByRole("searchbox", { name: "Search Wikipedia" });
        this.searchButton = this.page.getByRole("button", { name: "Search" });
    }

    async openWikipediaHomePage() {
        await this.page.goto(this.url);
    }

    async clickEnglishLink() {
        await this.englishLink.click();
    }

    async enterSearchText(input: string) {
        await this.searchInput.fill(input);
    }

    async clickSearchButton() {
        await this.searchButton.click();
    }
}