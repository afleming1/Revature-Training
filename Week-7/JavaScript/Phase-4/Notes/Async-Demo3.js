fetch("https://dummyjson.com/comments/1")
.then(response => response.json())
.then(comment => {
    console.log("Comment Received:", comment);

    return fetch(`https://dummyjson.com/posts/${comment.postId}`);
})
.then((postResponse) => postResponse.json())
.then((post) => console.log("Associated Post Received:", post));