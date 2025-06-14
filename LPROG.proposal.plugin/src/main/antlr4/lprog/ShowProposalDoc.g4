grammar ShowProposalDoc;

program: (portugueseProposal | englishProposal) NEWLINE* EOF;

/*
 * Parser Rules
 */
portugueseProposal: portugueseSingular | portuguesePlural;

portugueseSingular:
    singularGreetingsPT
    representativename
    companyPT
    referencePT
    titlePT
    singularBodyPT
    singularClosingPT
    signaturePT
    pageBreak
    attachmentPT;

portuguesePlural:
    greetingsPT
    companyPT
    referencePT
    titlePT
    bodyPT
    closingPT
    signaturePT
    pageBreak
    attachmentPT;

greetingsPT: GREETINGS_PT NEWLINE;
singularGreetingsPT: SINGULAR_GREETINGS_PT NEWLINE;
representativename: name NEWLINE;

companyPT:
    description NEWLINE
    description NEWLINE
    VAT_NUMBER NEWLINE NEWLINE;

referencePT: 'Referência ' number ' / ' date NEWLINE;
titlePT: 'Proposta de Show' NEWLINE NEWLINE;

bodyPT: bodyIntroPT NEWLINE bodyDetailsPT NEWLINE NEWLINE bodyInsurancePT NEWLINE NEWLINE;
singularBodyPT: singularBodyIntroPT NEWLINE bodyDetailsPT NEWLINE NEWLINE bodyInsurancePT NEWLINE NEWLINE;

bodyIntroPT:
    'A Shodrone tem o prazer de submeter à V/ apreciação uma proposta para execução de um show aéreo com drones, conforme descrição abaixo.';

singularBodyIntroPT:
    description ' é um cliente VIP e a Shodrone tem o prazer de submeter à V/ apreciação uma proposta para execução de um show aéreo com drones, conforme descrição abaixo.';

bodyDetailsPT:
    'A Shodrone é uma empresa que dá prioridade à segurança, pelo que usa a mais avançada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows são prévia e cuidadosamente testados/simulados com a tecnologia AI-Test© antes de serem apresentados ao cliente. No link ' LINK ' encontra-se um vídeo com a simulação do show proposto.';

bodyInsurancePT:
    'Com a aplicação do AI-Test©, um exclusivo da Shodrone, temos a confiança de oferecer um seguro de responsabilidade civil no valor de ' insurance_amount ' para o show. Os dados detalhados do show são apresentados em anexo.';

closingPT:
    'Estando certos que seremos alvo da V/ preferência.' NEWLINE NEWLINE
    'Subscrevemo-nos ao dispor.' NEWLINE NEWLINE;

singularClosingPT:
    'Ficamos a aguardar uma resposta em breve.' NEWLINE NEWLINE;

signaturePT:
    'Melhores cumprimentos,' NEWLINE NEWLINE
    name NEWLINE
    'CRM Manager' NEWLINE NEWLINE;

pageBreak: ('\f' | '[page break]' | NEWLINE)+;

attachmentPT:
    'Anexo – Detalhes do Show ' number NEWLINE NEWLINE
    'Local de realização – ' gps_location NEWLINE
    'Data – ' date NEWLINE
    'Hora – ' time NEWLINE
    'Duração – ' time ' minutos' NEWLINE NEWLINE
    droneListPT
    figureListPT;

droneListPT:
    '#Lista de drones utilizados' NEWLINE
    droneSetupPT+ NEWLINE;

figureListPT:
    '#Lista de figuras' NEWLINE
    (number ' – ' description NEWLINE?)+;


// ===================
// ENGLISH
// ===================
englishProposal: englishSingular | englishPlural;

englishSingular:
    singularGreetingsEN
    representativename
    companyEN
    referenceEN
    titleEN
    singularBodyEN
    singularClosingEN
    signatureEN
    pageBreak
    attachmentEN;

englishPlural:
    greetingsEN
    companyEN
    referenceEN
    titleEN
    bodyEN
    closingEN
    signatureEN
    pageBreak
    attachmentEN;

greetingsEN: GREETINGS_EN NEWLINE;
singularGreetingsEN: SINGULAR_GREETINGS_EN NEWLINE;

companyEN:
    description NEWLINE
    description NEWLINE
    VAT_NUMBER NEWLINE NEWLINE;

referenceEN: 'Reference ' number ' / ' date NEWLINE;
titleEN: 'Show Proposal' NEWLINE NEWLINE;

bodyEN: bodyIntroEN NEWLINE bodyDetailsEN NEWLINE NEWLINE bodyInsuranceEN NEWLINE NEWLINE;
singularBodyEN: singularBodyIntroEN NEWLINE bodyDetailsEN NEWLINE NEWLINE bodyInsuranceEN NEWLINE NEWLINE;

bodyIntroEN:
    'Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.';

singularBodyIntroEN:
    description ' is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.';

bodyDetailsEN:
    'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link ' LINK ' there is a video with a simulation of the proposed show.';

bodyInsuranceEN:
    'With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of ' insurance_amount ' for the show. Detailed show data is presented in the attachment.';

closingEN:
    'Being certain that we will be the target of your preference.' NEWLINE NEWLINE
    'We subscribe at your disposal.' NEWLINE NEWLINE;

singularClosingEN:
    'Looking forward to hearing from you soon.' NEWLINE NEWLINE;

signatureEN:
    'Best regards,' NEWLINE NEWLINE
    name NEWLINE
    'CRM Manager' NEWLINE NEWLINE;

attachmentEN:
    'Attachment – Show Details ' number NEWLINE NEWLINE
    'Location – ' gps_location NEWLINE
    'Date – ' date NEWLINE
    'Time – ' time NEWLINE
    'Duration – ' time ' minutes' NEWLINE NEWLINE
    droneListEN
    figureListEN;

droneListEN:
    '#List of used drones' NEWLINE
    droneSetupEN+ NEWLINE;

figureListEN:
    '#List of figures' NEWLINE
    (number ' – ' description NEWLINE?)+;

/*
 * Common rules
 */

droneSetupPT: code ' – ' number ' unidades.' NEWLINE;
droneSetupEN: code ' – ' number ' units.' NEWLINE;

description: (number | WORD | ' ' | '-' | '.' | ',' | '_')+;
name: WORD (' ' WORD)*;

coordinate: ('-')? number ('.' number)? (' ')? ('N'|'S'|'E'|'W')?;
gps_location: description;

code: (number | WORD | '-' | '.' | '_' | ' ')+;


date: (INT INT '-' INT INT '-' INT INT INT INT) | (INT INT '/' INT INT '/' INT INT INT INT) | (INT INT INT INT '-' INT INT '-' INT INT) | (INT INT INT INT '/' INT INT '/' INT INT);
time: INT INT ':' INT INT (':' INT INT)?;

insurance_amount: '€' (' ')? number ('.' INT (INT)?)? | number ('.' INT (INT)?)? (' ')? 'EUR'| number ('.' INT (INT)?)? (' ')? '€';

number: INT+;

/*
 * Lexer Rules
 */

VAT_NUMBER: INT INT INT INT INT INT INT INT INT;
LINK: 'http' ~[ \r\n\t]+;

GREETINGS_PT: 'Exmos. Senhores' (',')? | 'Exmas. Senhoras' (',')?;
SINGULAR_GREETINGS_PT: 'Exmo.' (' Senhor')? (',')? | 'Exma.' (' Senhora')? (',')?;
GREETINGS_EN: 'Dear Sirs' (',')?;
SINGULAR_GREETINGS_EN: 'Dear' (',')?;


INT: [0-9];
WORD: LETTER+;
LETTER: [a-zA-Zà-öÀ-Öø-ÿ];

NEWLINE: '\r'? '\n';
WS: [ \t\r]+ -> skip;
COMMENT: '//' ~[\r\n]* -> skip;