grammar DroneLanguage086;

program: header typesSection variablesSection instructionsSection;

header: 'DroneOne' 'programming' 'language' 'version' versionNumber;

versionNumber: NUMBER ('.' NUMBER)?;

typesSection: 'Types' typeDescription+;

typeDescription: TYPE_NAME '-' typeDefinition;

typeDefinition:
      simpleType
    | vectorType
    | floatingPointType
    | integerType
    ;

simpleType: 'floating' 'point' 'number' ('in' UNIT)?;

vectorType: '(' 'x' ',' 'y' ',' 'z' ')' (',' 'so' 'that' 'x' ',' 'y' 'and' 'z' 'are' 'floating' 'point' 'numbers' 'in' UNIT)?;

floatingPointType: 'floating' 'point' 'number' ('in' UNIT)?;

integerType: 'integer' 'number' ('in' UNIT)?;

UNIT: 'm' | 'm/s' | 'rad/s' | 'ms';

variablesSection: 'Variables' variableDeclaration+;

variableDeclaration: TYPE_NAME ID '=' expression ';';

// EXPRESSIONS

expression
    : vectorExpr                             # vectorExpression
    | vectorExpr SUB vectorExpr             # vectorSubtraction
    | floatExpr                             # floatExpression
    | arrayExpr                            # arrayExpression
    ;

vectorExpr: '(' floatExpr ',' floatExpr ',' floatExpr ')';

arrayExpr: '(' '(' vectorExpr (',' vectorExpr)* ')' ')';

floatExpr
    : NUMBER
    | PI
    | floatExpr op=(MUL|DIV|ADD|SUB) floatExpr
    | ID
    ;

// INSTRUCTIONS

instructionsSection: 'Instructions' instruction+;

instruction
    : 'takeOff' '(' floatExpr ',' floatExpr ')' ';'
    | 'land' '(' floatExpr ')' ';'
    | 'move' '(' (vectorExpr | ID | arrayExpr) ',' floatExpr (',' floatExpr)? ')' ';'
    | 'movePath' '(' arrayExpr ',' floatExpr ')' ';'
    | 'hoover' '(' floatExpr ')' ';'
    | 'lightsOn' '(' ')' ';'
    | 'lightsOff' '(' ')' ';'
    | 'blink' '(' floatExpr ')' ';'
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

WS: [ \t\r\n]+ -> skip;
COMMENT: '//' ~[\r\n]* -> skip;
