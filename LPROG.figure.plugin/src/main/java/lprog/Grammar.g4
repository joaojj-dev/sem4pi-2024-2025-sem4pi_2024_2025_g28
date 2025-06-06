grammar Grammar;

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
velocityDeclaration: VELOCITY ID '=' expression ';';
distanceDeclaration: DISTANCE ID '=' expression ';';

lineDeclaration: LINE ID '(' vectorParameter ',' expression ',' ID ')' ';';
rectangleDeclaration: RECTANGLE ID '(' vectorParameter ',' expression ',' expression ',' ID ')' ';';
circleDeclaration: CIRCLE ID '(' vectorParameter ',' expression ',' ID ')' ';';
circumferenceDeclaration: CIRCUMFERENCE ID '(' vectorParameter ',' expression ',' ID ')' ';';

expression:
      NUMBER
    | PI
    | expression operation=(MUL|DIV) expression
    | expression operation=(ADD|SUB) expression
    | ID;

vector: '(' NUMBER ',' NUMBER ',' NUMBER ')';
vectorParameter: vector | ID;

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
    ID '.' methodCall ';'
    | ID '=' expression ';'
    | ID '(' vectorParameter ',' expression ',' expression ')' ';'
    | ID '(' vectorParameter ',' expression ')' ';';

methodCall:
    LIGHTSON '(' color ')'
    | LIGHTSOFF ('()')?
    | MOVE '(' vectorParameter ',' expression ',' expression ')'
    | MOVEPOSITION '(' vectorParameter ',' expression ')'
    | ROTATE '(' vectorParameter ',' vectorParameter ',' expression ',' expression ')';

pause: PAUSE '(' expression ')' ';';

color: RED | GREEN | YELLOW;

MUL: '*';
DIV: '/';
ADD: '+';
SUB: '-';
PI: 'PI';
LIGHTSON: 'lightsOn';
LIGHTSOFF: 'lightsOff';
MOVE: 'move';
MOVEPOSITION: 'movePosition';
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

WS: [ \t\r\n]+ -> skip; // skip tabs, spaces, and newlines ;
COMMENT: '//' ~[\r\n]* -> skip; // skip comments