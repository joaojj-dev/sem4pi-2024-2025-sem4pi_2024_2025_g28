grammar Figure;

program: header declaration+ (beforeBlock)? executionBlock (afterBlock)?;

header: 'DSL' 'version' versionNumber ';';

versionNumber: NUMBER ('.' NUMBER)+;

declaration:
      droneTypeDeclaration
    | positionDeclaration
    | velocityDeclaration
    | distanceDeclaration
    | lineDeclaration
    | rectangleDeclaration
    | circleDeclaration
    | circumferenceDeclaration;

droneTypeDeclaration: DRONETYPE ID ';';

positionDeclaration: POSITION ID '=' vector ';';
velocityDeclaration: VELOCITY ID '=' positiveExpression ';';
distanceDeclaration: DISTANCE ID '=' positiveExpression ';';

lineDeclaration: LINE ID '(' vectorParam ',' positiveExpression ',' ID ')' ';';
rectangleDeclaration: RECTANGLE ID '(' vectorParam ',' positiveExpression ',' positiveExpression ',' ID ')' ';';
circleDeclaration: CIRCLE ID '(' vectorParam ',' positiveExpression ',' ID ')' ';';
circumferenceDeclaration: CIRCUMFERENCE ID '(' vectorParam ',' positiveExpression ',' ID ')' ';';

expression
    : NUMBER
    | PI
    | expression operation=(MUL|DIV) expression
    | expression operation=(ADD|SUB) expression
    | ID;

positiveExpression:
    expression;

vector: '(' NUMBER ',' NUMBER ',' NUMBER ')';
vectorParam: vector | ID;

beforeBlock: BEFORE beforeElement+ ENDBEFORE;
groupBlock: GROUP statementBlock ENDGROUP;
afterBlock: AFTER afterElement+ ENDAFTER;

executionBlock: executionElement+;

executionElement:
      statement
    | pause
    | groupBlock
    ;

beforeElement: statement | groupBlock;
afterElement: statement | groupBlock;

statementBlock: statement+;

statement:
    ID '.' methodCall ';';

methodCall:
    LIGHTSON '(' color ')'
    | LIGHTSOFF ('()')?
    | MOVE '(' vectorParam ',' expression ',' expression ')'
    | MOVEPOS '(' vectorParam ',' expression ')'
    | ROTATE '(' vectorParam ',' vectorParam ',' expression ',' expression ')';

pause: PAUSE '(' positiveExpression ')' ';';

color: RED | GREEN | YELLOW;

divMulOperation: expression (MUL | DIV) expression;
addSubOperation: expression (ADD | SUB) expression;
id: ID;
number: NUMBER;
space: WS;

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

ID: [a-zA-Z_][a-zA-Z_0-9]*;

NUMBER: '-'? [0-9]+ ('.' [0-9]+)?;

WS: [ \t\r\n]+ -> skip; // skip spaces, tabs, newlines ;
COMMENT: '//' ~[\r\n]* -> skip; // skip single-line comments