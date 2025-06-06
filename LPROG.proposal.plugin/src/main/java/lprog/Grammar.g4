grammar Grammar;

program: (section | TEXT_LINE | EMPTY_LINE)* EOF;

section
    : dearSection
    | referenceSection
    | proposalSection
    | bestRegardsSection
    | attachmentSection
    ;

dearSection: DEAR_LINE;
referenceSection: REFERENCE_LINE;
proposalSection: (SHOW_PROPOSAL_LINE | PROPOSTA_SHOW_LINE);
bestRegardsSection: (BEST_REGARDS_LINE | SUBSCREVO_LINE);
attachmentSection: (ATTACHMENT_LINE | ANEXO_LINE) (TEXT_LINE | listSection | EMPTY_LINE)*;
listSection: LIST_HEADER_LINE (LIST_ITEM_LINE | LIST_ELLIPSIS | EMPTY_LINE)+;

TEXT_LINE: ~[\r\n]+ '\r'? '\n';

EMPTY_LINE: '\r'? '\n';

LIST_ELLIPSIS: '...' '\r'? '\n';

DEAR_LINE: (('Dear'|'Dear Sirs'|'Exmos. Senhores').*)? '\r'? '\n';
REFERENCE_LINE: (('Reference'|'Referência').*)? '\r'? '\n';
SHOW_PROPOSAL_LINE: ('Show Proposal'.*)? '\r'? '\n';
PROPOSTA_SHOW_LINE: ('Proposta de Show'.*)? '\r'? '\n';
BEST_REGARDS_LINE: ('Best regards,'.*)? '\r'? '\n';
SUBSCREVO_LINE: (('Subscrevemo-nos ao dispor.'|'Subscrevemo-nos ao dispor'|'Melhores cumprimentos,').*)? '\r'? '\n';
ATTACHMENT_LINE: ('Attachment'.*)? '\r'? '\n';
ANEXO_LINE: ('Anexo'.*)? '\r'? '\n';
LIST_HEADER_LINE: (('#List of used drones'|'#Lista de drones utilizados'|'#List of figures'|'#Lista de figuras').*)? '\r'? '\n';
LIST_ITEM_LINE: ~[\r\n]+ '\r'? '\n';

WS: [ \t]+ -> skip;