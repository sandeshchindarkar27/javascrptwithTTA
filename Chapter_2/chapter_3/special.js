console.log("infinity:" + Infinity) // Output: infinity: Infinity
console.log("negative infinity:" + -Infinity) // Output: negative infinity: -Infinity
console.log("1 / 0:" + (1 / 0)) // Output: 1 / 0: Infinity
console.log("-1 / 0:" + (-1 / 0)) // Output: -1 / 0: -Infinity
console.log("typeof Infinity:" + typeof Infinity) // Output: typeof Infinity: number

console.log("NaN:" + NaN) // Output: NaN: NaN
console.log("typeof NaN:" + typeof NaN) // Output: typeof NaN: number   
console.log("0 / 0:" + (0 / 0)) // Output: 0 / 0: NaN
console.log("typeof (0 / 0):" + typeof (0 / 0)) // Output: typeof (0 / 0): number   
console.log("Hello" * 10) // Output: HelloNaN   
console.log("typeof (Hello * 10):" + typeof ("Hello" * 10)) // Output: typeof (Hello * 10): number  
