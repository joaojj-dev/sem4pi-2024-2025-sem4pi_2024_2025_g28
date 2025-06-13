grammar ShowDSL;


/*
 * Show Rules
 */

show: showIdentification NEWLINE+ figureBlock+ NEWLINE* EOF;

showIdentification: SHOW_ID ': ' id (':' |';')?;

figureBlock: NEWLINE+ figureIdentification NEWLINE+ figureContent NEWLINE*;

figureIdentification: 'Figure ' INT ' - ' id (':' |';')?;

figureContent: program;

/*---------------------------------------*/

program: header declaration+ (beforeBlock)? executionBlock (afterBlock)?;

header: 'DSL version ' versionNumber space* ';' NEWLINE*;

versionNumber: number ('.' INT)*;

declaration:
      droneTypeDeclaration
    | positionDeclaration
    | velocityDeclaration
    | distanceDeclaration
    | lineDeclaration
    | rectangleDeclaration
    | circleDeclaration
    | circumferenceDeclaration;

droneTypeDeclaration: DRONETYPE space id space* ';' NEWLINE*;

positionDeclaration: POSITION space id space* '=' space* vector space* ';' NEWLINE*;
velocityDeclaration: VELOCITY space id space* '=' space* expression space*';' NEWLINE*;
distanceDeclaration: DISTANCE space id space* '=' space* expression space*';' NEWLINE*;

lineDeclaration: LINE space id '(' space* vectorParam space* ',' space* expression space*','space* id space*')' space* ';' NEWLINE*;
rectangleDeclaration: RECTANGLE space id '(' space* vectorParam space*','space* expression space*','space* expression space*','space* id space*')' space* ';' NEWLINE*;
circleDeclaration: CIRCLE space id '('space* vectorParam space*','space* expression space*','space* id space*')' space* ';' NEWLINE*;
circumferenceDeclaration: CIRCUMFERENCE space id '('space* vectorParam space*','space* expression space*','space* id space*')' space* ';' NEWLINE*;

expression:
      number
    | PI
    | expression space* divMulOperation space* expression
    | expression space* addSubOperation space* expression
    | id;


vector: '(' space* number space*','space* number space*','space* number space*')';
vectorParam: vector | id;

beforeBlock: BEFORE NEWLINE* beforeElement+ NEWLINE* ENDBEFORE NEWLINE*;
groupBlock: space* GROUP NEWLINE* statementBlock NEWLINE* space* ENDGROUP NEWLINE*;
afterBlock: AFTER NEWLINE* afterElement+ NEWLINE* ENDAFTER NEWLINE*;

executionBlock: executionElement+ NEWLINE*;

executionElement:
      statement
    | pause
    | groupBlock
    ;

beforeElement: space* (statement | groupBlock);
afterElement: space* (statement | groupBlock);

statementBlock: (space* statement)+ NEWLINE*;

statement:
    id '.' methodCall space* ';' NEWLINE*;

methodCall:
    LIGHTSON '('space* color space*')'
    | LIGHTSOFF ('(' space* ')')?
    | MOVE '('space* vectorParam space*','space* expression space*','space* expression space*')'
    | MOVEPOS '('space* vectorParam space*','space* expression space*')'
    | ROTATE '('space* vectorParam space*','space* vectorParam space*','space* expression space*','space* expression space*')';

pause: PAUSE '('space* expression space*')' space* ';' NEWLINE*;

color: RED | GREEN | YELLOW;

divMulOperation: DIV | MUL;
addSubOperation: ADD | SUB;

id: (INT | '-' | '_' | LETTERS)+;
number: (('-'? INT ('.' INT)?) | '0');
space: (' ') | TAB;

/*----------------------------------------*/

MUL: '*';
DIV: '/';
ADD: '+';
SUB: '-';
PI: 'PI';
LIGHTSON: 'lightsOn';
LIGHTSOFF: 'lightsOff';
MOVE: 'move';
MOVEPOS: 'movePos';
ROTATE: 'rotate';
PAUSE: 'pause';
RED: 'RED';
GREEN: 'GREEN';
YELLOW: 'YELLOW';
CIRCUMFERENCE: 'Circumference';
LINE: 'Line';
RECTANGLE: 'Rectangle';
CIRCLE: 'Circle';
DISTANCE: 'Distance';
VELOCITY: 'Velocity';
DRONETYPE: 'DroneType';
POSITION: 'Position';
GROUP: 'group';
ENDGROUP: 'endgroup';
BEFORE: 'before';
ENDBEFORE: 'endbefore';
AFTER: 'after';
ENDAFTER: 'endafter';

SHOW_ID: [Ss] 'how ' ('ID'|'Id'|'id');

INT: [1-9][0-9]*;
LETTERS: [a-zA-Z]+;

TAB: [\t];
NEWLINE: ('\r'? ' '? '\n');
COMMENT: '//' ~[\r\n]* -> skip;