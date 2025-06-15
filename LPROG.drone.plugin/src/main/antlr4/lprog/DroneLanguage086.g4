grammar DroneLanguage086;

program: header variablesSection* instructionsSection*;

header: 'DroneOne' 'programming' 'language' 'version' versionNumber;

versionNumber: NUMBER (('.' NUMBER)+)?;

typeDefinition:
      simpleType
    | floatingPointType
    | integerType
    ;

simpleType: 'floating' 'point' 'number';

floatingPointType: 'floating' 'point' 'number';

integerType: 'integer' 'number';

variablesSection: variableDeclaration+;

variableDeclaration: TYPE_NAME ID '=' expression ';';

// EXPRESSIONS

expression
    : vectorExpr                             # vectorExpression
    | vectorExpr SUB vectorExpr             # vectorSubtraction
    | floatExpr                             # floatExpression
    | arrayExpr                            # arrayExpression
    ;

vectorExpr: '(' floatExpr ',' floatExpr ',' floatExpr ')';

arrayExpr: '(' vectorExpr (',' vectorExpr)* ')';

floatExpr
    : NUMBER
    | PI
    | floatExpr op=(MUL|DIV|ADD|SUB) floatExpr
    | ID
    ;

// INSTRUCTIONSwaypoints

instructionsSection: instruction+;

instruction
    : 'takeOff' '(' (floatExpr | ID) ',' (floatExpr | ID) ')' ';'
    | 'land' '(' (floatExpr | ID) ')' ';'
    | 'move' '(' (vectorExpr | ID | arrayExpr) ',' (floatExpr | ID) (',' (floatExpr | ID))? ')' ';'
    | 'movePath' '(' (arrayExpr | ID) ',' (floatExpr | ID) ')' ';'
    | 'hoover' '(' (floatExpr | ID) ')' ';'
    | 'lightsOn' '(' COLOR? ')' ';'
    | 'lightsOff' '(' ')' ';'
    | 'blink' '(' (floatExpr | ID) ')' ';'
    ;

// TOKENS

TYPE_NAME: 'Position' | 'Vector' | 'LinearVelocity' | 'AngularVelocity' | 'Distance' | 'Time';

ID: [a-zA-Z_][a-zA-Z_0-9]*;

NUMBER: '-'? [0-9]+ ('.' [0-9]+)?;

PI: 'PI';

MUL: '*';
DIV: '/';
ADD: '+';
SUB: '-';

COLOR: 'red' | 'green' | 'yellow';

WS: [ \t\r\n]+ -> skip;
COMMENT: '//' ~[\r\n]* -> skip;