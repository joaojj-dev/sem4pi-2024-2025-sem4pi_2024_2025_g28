grammar ProposalTemplate;

program: (proposalPT | proposalEN) NEWLINE* EOF;

/*
* Parser Rules
*/


proposalPT:
commonBlock
attachmentPT;

proposalEN:
commonBlock
attachmentEN;

commonBlock:
companyInfo NEWLINE
reference NEWLINE
body NEWLINE
insurance NEWLINE
closing NEWLINE
signature NEWLINE
pageBreak NEWLINE;

companyInfo:
TEXT NEWLINE
(TEXT? REPRESENTATIVE_PLACEHOLDER? TEXT? NEWLINE)?
TEXT? CUSTOMER_PLACEHOLDER TEXT? TEXT? NEWLINE
TEXT? ADDRESS_PLACEHOLDER TEXT? NEWLINE
TEXT? VAT_NUMBER_PLACEHOLDER TEXT? NEWLINE;

reference:
TEXT? PROPOSAL_NUMBER_PLACEHOLDER TEXT? DATE_PLACEHOLDER TEXT? NEWLINE
TEXT? NEWLINE;

body:
(TEXT? CUSTOMER_PLACEHOLDER TEXT? NEWLINE)?
(TEXT NEWLINE)*
TEXT? LINK_PLACEHOLDER TEXT? NEWLINE
(TEXT NEWLINE)*;

insurance:
(TEXT NEWLINE)*
TEXT? INSURANCE_PLACEHOLDER TEXT? NEWLINE
(TEXT NEWLINE)*;

closing:
(TEXT NEWLINE+)+;

signature:
CRM_MANAGER_PLACEHOLDER NEWLINE 'CRM Manager' NEWLINE;

pageBreak:
PAGE_BREAK_PLACEHOLDER NEWLINE;



attachmentPT:
'Anexo – Detalhes do Show ' PROPOSAL_NUMBER_PLACEHOLDER NEWLINE NEWLINE
'Local de realização – ' GPS_LOCATION_PLACEHOLDER NEWLINE
'Data – ' EVENT_DATE_PLACEHOLDER NEWLINE
'Hora – ' EVENT_TIME_PLACEHOLDER NEWLINE
'Duração – ' DURATION_PLACEHOLDER (' minutos' | ' mins') NEWLINE NEWLINE
droneListPT
figureListPT;

droneListPT:
'#Lista de drones utilizados' NEWLINE
MODEL_PLACEHOLDER ' – ' QUANTITY_PLACEHOLDER ' unidades.' NEWLINE
DOTS NEWLINE NEWLINE;

figureListPT:
'#Lista de figuras' NEWLINE
POSITION_IN_SHOW_PLACEHOLDER ' – ' FIGURE_NAME_PLACEHOLDER NEWLINE
DOTS NEWLINE*;


attachmentEN:
'Attachment – Show Details ' PROPOSAL_NUMBER_PLACEHOLDER NEWLINE NEWLINE
'Location – ' GPS_LOCATION_PLACEHOLDER NEWLINE
'Date – ' EVENT_DATE_PLACEHOLDER NEWLINE
'Time – ' EVENT_TIME_PLACEHOLDER NEWLINE
'Duration – ' DURATION_PLACEHOLDER (' minutes' | ' mins') NEWLINE NEWLINE
droneListEN
figureListEN;

droneListEN:
'#List of used drones' NEWLINE
MODEL_PLACEHOLDER ' – ' QUANTITY_PLACEHOLDER ' units.' NEWLINE
DOTS NEWLINE NEWLINE;

figureListEN:
'#List of figures' NEWLINE
POSITION_IN_SHOW_PLACEHOLDER ' – ' FIGURE_NAME_PLACEHOLDER NEWLINE
DOTS NEWLINE*;

/*
* Lexer Rules
*/

REPRESENTATIVE_PLACEHOLDER : '[' [Cc] 'ustomer ' [Rr] 'epresentative ' [Nn] 'ame]';
CUSTOMER_PLACEHOLDER : '[' [Cc] 'ompany ' [Nn] 'ame]';
ADDRESS_PLACEHOLDER : '[' [Aa] 'ddress ' [Ww] 'ith ' [Pp] 'ostal ' [Cc] 'ode ' [Aa] 'nd ' [Cc] 'ountry]';
VAT_NUMBER_PLACEHOLDER : '[' ([Vv] 'at ' | 'VAT ') [Nn] 'umber]';
PROPOSAL_NUMBER_PLACEHOLDER : '[' ([Ss] 'how ')? [Pp] 'roposal ' [Nn] 'umber]';
DATE_PLACEHOLDER : '[' [Dd] 'ate]';
LINK_PLACEHOLDER : '[' [Ll] 'ink ' [Tt] 'o ' [Ss] 'how ' [Vv] 'ideo]' | '[' [Ll] 'ink ' [Tt] 'o ' [Ss] 'how\'s ' [Ss] 'imulation ' [Vv] 'ideo]';
INSURANCE_PLACEHOLDER : '[' ( [Ii] 'nsurance ' [Aa] 'mount' | [Vv] 'alor ' [Dd] 'o ' [Ss] 'eguro' ) ']';
CRM_MANAGER_PLACEHOLDER : '[' ([Cc][Rr][Mm] ' ') [Mm] 'anager ' [Nn] 'ame]';
PAGE_BREAK_PLACEHOLDER : '[' [Pp] 'age ' [Bb] 'reak]';
GPS_LOCATION_PLACEHOLDER : '[' ([Gg][Pp][Ss] ' ') [Cc] 'oordinates ' [Oo] 'f ' [Tt] 'he ' [Ll] 'ocation]';
EVENT_DATE_PLACEHOLDER : '[' [Dd] 'ate ' [Oo] 'f ' [Tt] 'he ' [Ee] 'vent]';
EVENT_TIME_PLACEHOLDER : '[' [Tt] 'ime ' [Oo] 'f ' [Tt] 'he ' [Ee] 'vent]';
DURATION_PLACEHOLDER : '[' [Dd] 'uration]';
MODEL_PLACEHOLDER : '[' [Mm] 'odel]';
QUANTITY_PLACEHOLDER : '[' [Qq] 'uantity]';
POSITION_IN_SHOW_PLACEHOLDER : '[' [Pp] 'osition ' [Ii] 'n ' [Ss] 'how]';
FIGURE_NAME_PLACEHOLDER : '[' [Ff] 'igure ' [Nn] 'ame]';
NEWLINE: ('\r'? ' '? '\n');
DOTS: '...' (' ')*;
TEXT : ~('[' | ']' | '\r' | '\n')+;
COMMENT: '//' ~[\r\n]* -> skip;