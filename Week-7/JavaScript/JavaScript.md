# JavaScript Introduction
Primarily used for web development
- Angular
- React
- Vue.js

| Language / Use Case  | Library / Definition          | Framework / Definition                                  |
|----------------------|-------------------------------|---------------------------------------------------------|
| JavaScript           | React, Lodash                 | Angular, Vue.js, NextJS                                 |
| JavaScript           | Axios, d3.js, zod             |                                                         |
| JavaScript           | **Playwright**                | Playwright Test                                         |
| Used for Programming | A collection of reusable code | Predefined structure for building applications or tests |

JavaScript Tools:
- Package Managers: `npm`, `yarn`, etc...
    - Install and manage dependencies
- Package Executors: 
    - `npx`, `npm exec`
- Compilers / Transpilers:
    - TypeScript
    - Babel
    - Swc
- Module Bundlers:
    - Webpack
    - Vite
    - Esbuild
    - Rollup
- Build Tools:
    - Vite
    - Parcel
- Linters:
    - ESLint
    - Prettier

**JavaScript** has several use cases, including the following areas:

## Backend Applications
- REST APIs
- Microservices
- Server Side Applications

## FullStack Development
- Next.js
- Nuxt.js

## Mobile Applications
- React Native

## Desktop Applications
- API Testing

## Performance Testing
- Load Testing
- Stress Testing

## AI & Machine Learning
- Langchain.js
- TensorFlow.js

## Serverless Functions
- AWS Lambda
- Google Functions
- Azure Functions

### Inside the Browsers:
- JavaScript engine - responsible for executing JavaScript code in the browser.
- Chrome - V8 engine
- Mozilla Firefox - SpiderMonkey engine
- Internet Explorer - Chakra engine
- Safari - JavaScriptCore engine

After 2008, when **Node.js** was introduced, JavaScript became a popular language for backend development as well. It is now used in many areas of software development, including web development, mobile app development, and desktop application development.
Node.js is a runtime environment that can run JavaScript code outside of a web browser.

**NodeJS:**
- Run Time Environment for JavaScript
- v8

## History of JavaScript
- 1995 – JavaScript was introduced
- 1997 – Submitted to ECMA for standardization
- 1997 – **ECMAScript 1 (ES1)** was released
- 1998 – **ECMAScript 2 (ES2)** was released
- 1999 – **ECMAScript 3 (ES3)** was released
- 2009 – **ECMAScript 5 (ES5)** was released which is now referred to as legacy JavaScript
- 2015 – **ECMAScript 6 (ES6)** was released which introduced several modern features
    - Module System
    - Introduced the `let` and `const` keywords
    - Arrow Functions
    - Object Destructuring
    - Spread / Rest Operators
    - Promises
    - `async` / `await`
    - Classes & Objects
- 2016 – **ECMAScript 7 (ES7)** was released

## Browser Runtime vs Node.js Runtime
|            | Browser                              | Node.js                                       |
|------------|--------------------------------------|-----------------------------------------------|
| Runs       | Inside a web page                    | On your computer / CI server                  |
| Extra APIS | `window`, `document`, DOM, `alert()` | `fs` (files), `process`, `require` / `import` |
| Used for   | Website behavior                     | Servers, CLI tools, **Playwright tests**      |

## Undefined vs Null
- **`undefined`**: A variable that has been declared but has not yet been assigned a value.
- **`null`**: A variable that has been explicitly assigned a value of `null

## Functions
In JavaScript, functions are first-class objects
- Functions can be assigned to a variable
    ```js
    const sayHello = function() {
    console.log("Saying Hello");
    }
    
    const sayHello = () => console.log("Saying Hello");
    ````
- A function can be passed as an argument to another function (callback)
    ```js
    function greet(fn) {
    fn();
    }
    
    greet(sayHello);
    ```    

    ```js
    function multiplier(factor) {
        return (number) => number * factor;
    }
    
    const double = multiplier(2);
    
    console.log(`Double: ${double(5)} | Typeof Double: ${typeof double}`);
    ```
- Functions can be stored inside arrays, lists, or as properties of objects
    
```js
const config = {};
```