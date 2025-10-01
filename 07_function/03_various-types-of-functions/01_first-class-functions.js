/** 
 * 일급 객체
 * 자바스크립트에서 함수는 '값(value)'으로 취급될 수 있다.
 */

// 1. 변수에 담을 수 있다. (함수 표현식)
var sayHello = function() {
    console.log('안녕!!');
}

sayHello();

// 2. 객체의 속성으로 담을 수 있다.(메서드)
var myObject = {
    sayHi : function(){
        console.log('반가워~!')
    },
    // 최신 문법으로 아래와 같이 단축해서 사용 가능하다.
    sayBye() {
        console.log('잘가~');
    }
}

myObject.sayHi();
myObject.sayBye();

// 3. 함수의 인자(argument)로 전달할 수 있다.
// 4. 함수의 결과(return value)로 반환될 수 있다.

function manager(task, count){
    console.log('매니저가 업무를 지시합니다.');
    for(let i =0; i < count; i ++){
        task();
    }
}


manager(sayHello,2);



// 고차 함수 : 함수를 인자로 받는 함수
function calculator(calculateCallback, a,b){
    console.log('계산을 시작합니다');
    const result = calculateCallback(a,b);
    return result;
}

// 콜백 함수들
function add(a,b){
    return a+b;
}

function multiply(a,b){
    return a*b;
}

// 고차 함수에 콜백 함수를 '재료'처럼 전달
var addResult = calculator(add,10,5);
console.log('덧셈결과:', addResult);

var multiplyResult = calculator(multiply,10,5);
console.log('곱셈 결과:', multiplyResult)

const numbers = [3,10,1,4,2]

// .sort() 라는 고차함수에 '정렬 기준'을 담은 콜백 함수를 전달합니다.
numbers.sort(function(a,b){
    // a - b가 음수면 a가 앞으로, 양수면 b가 앞으로 정렬
    return a - b; // 오름차순 정렬 기준
    // return b - a; // 내림차순 정렬 기준
});

console.log(numbers);


