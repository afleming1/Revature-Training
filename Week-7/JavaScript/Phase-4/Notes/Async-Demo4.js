async function getAllData() {
    const [comment, post, product] = await Promise.all([
        fetch("https://dummyjson.com/comments/1"),
        fetch("https://dummyjson.com/posts/1"),
        fetch("https://dummyjson.com/products/1")
    ]);

    console.log("All Data Loaded");
    console.log("Comment:", comment);
    console.log("Post:", post);
    console.log("Product:", product);
}

await getAllData();