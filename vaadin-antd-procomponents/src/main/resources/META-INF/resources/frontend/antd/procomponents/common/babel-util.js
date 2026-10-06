//import { transform } from '@babel/standalone';
import { transform } from 'sucrase';
import React from 'react';
import * as antd from 'antd';



// function parseToFunction(script) {
//   window.antd = antd;
//   window.React = React;
//   //
//   if (!script || typeof script != "string") {
//     return null;
//   }
//   const code1 = transform(script, { presets: ['react'] }).code;
//   console.log("parseToFunction code1:", code1);
//   const func1 = eval(code1);
//   return func1;
// }

export function parseToFunction(script) {
    //console.log("self1:", self)
    window.antd = antd;
    window.React = React;
    //
    if (!script || typeof script != "string") {
        return null;
    }
    const code1 = transform(script, {
        transforms: ['typescript', 'jsx'],
        jsxRuntime: 'classic'  // 或 'automatic'
    }).code;
    //console.log("parseToFunction code1:", code1);
    const func1 = eval(code1);
    return func1;
}



export function parseToFunction3(script, self) {
    // 如果没有使用，这一行会被优化掉！
    const selfElement = self;
    //
    selfElement.$server;

    window.antd = antd;
    window.React = React;
    //
    if (!script || typeof script != "string") {
        return null;
    }
    const code1 = transform(script, {
        transforms: ['typescript', 'jsx'],
        jsxRuntime: 'classic'  // 或 'automatic'
    }).code;
    //console.log("parseToFunction3 code1:", code1);
    //
    const func1 = eval(code1);
    return func1;
}




//export default parseToFunction;



